package com.example.ecommerce.Di

import CloudinaryApi
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore
import com.google.firebase.storage.FirebaseStorage
import com.google.firebase.storage.storage
import createCloudinaryService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class CloudinaryModule {

    private val CLOUD_NAME = "dcbqfh2lo"
    @Singleton
    @Provides
    fun provideCloudinaryApi(): CloudinaryApi {
        return createCloudinaryService(CLOUD_NAME)
    }

}