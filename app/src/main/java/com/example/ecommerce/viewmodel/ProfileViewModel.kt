import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import java.io.File

class ProfileViewModel : ViewModel() {

    private val firestore = FirebaseFirestore.getInstance()


    val cloudinary = createCloudinaryService("dcbqfh2lo")
    private var _profileUrl: MutableStateFlow<String?> = MutableStateFlow<String?>(null)
    val profileUrl: StateFlow<String?> = _profileUrl
    fun uploadProfileImage(
        userId: String,
        filePath: String,
        onResult: (Boolean, String?) -> Unit
    ) {
        viewModelScope.launch {
            try {
                val file = File(filePath)

                // Convert file → RequestBody
                val requestFile =
                    file.asRequestBody("image/*".toMediaTypeOrNull())

                // File part
                val filePart = MultipartBody.Part.createFormData(
                    "file",
                    file.name,
                    requestFile
                )

                // Upload preset part
                val presetPart = MultipartBody.Part.createFormData(
                    "upload_preset",
                    "profile_images"
                )

                // Make API call
                val response = cloudinary.uploadImage(filePart, presetPart)

                if (response.isSuccessful) {
                    val imageUrl = response.body()?.bestUrl

                    if (!imageUrl.isNullOrEmpty()) {
                        // Save to Firestore
                        firestore.collection("users")
                            .document(userId)
                            .set(
                                mapOf("profileUrl" to imageUrl),
                                SetOptions.merge()
                            )
                            .addOnSuccessListener { onResult(true, imageUrl) }
                            .addOnFailureListener { e -> onResult(false, e.message) }

                    } else {
                        onResult(false, "Cloudinary did not return a URL")
                    }
                } else {
                    onResult(false, response.errorBody()?.string())
                }

            } catch (e: Exception) {
                onResult(false, e.message)
            }
        }
    }
    fun getUserProfileImage(userId: String) {
        firestore.collection("users")
            .document(userId)
            .get()
            .addOnSuccessListener { snapshot ->
                snapshot.getString("profileUrl")?.let {
                    _profileUrl.value = it
                }
            }
    }
}
