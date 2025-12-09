package com.example.ecommerce.repositories

import com.example.ecommerce.ApiClient.CloudinaryApi
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions
import createCloudinaryService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import java.io.File
import java.io.IOException
import javax.inject.Inject

class ProfileRepository @Inject constructor(
    private val auth: FirebaseAuth,
    private val fireStore : FirebaseFirestore,
    private val cloudinary: CloudinaryApi
) {



suspend fun uploadProfileImage(
    userId: String,
    filePath: String
): String {
    val file = File(filePath)

    val requestFile = file.asRequestBody("image/*".toMediaTypeOrNull())
    val filePart = MultipartBody.Part.createFormData("file", file.name, requestFile)
    val presetPart = MultipartBody.Part.createFormData("upload_preset", "profile_images")

    val response = cloudinary.uploadImage(filePart, presetPart)

    if (!response.isSuccessful) {
        throw IOException(response.errorBody()?.string() ?: "Cloudinary upload failed")
    }

    val imageUrl = response.body()?.bestUrl

    if (imageUrl.isNullOrEmpty()) {
        throw IOException("Cloudinary did not return a URL")
    }


    fireStore.collection("users")
        .document(userId)
        .set(
            mapOf("profileUrl" to imageUrl),
            SetOptions.merge()
        )
        .await()

    return imageUrl
}
    suspend fun getUserProfileImage(userId: String): String? {
        val snapshot = fireStore.collection("users")
            .document(userId)
            .get()
            .await()

        return snapshot.getString("profileUrl")
    }
}