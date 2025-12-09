
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

interface CloudinaryApi {
    @Multipart
    @POST("image/upload")
    suspend fun uploadImage(
        @Part file: MultipartBody.Part,
        @Part preset: MultipartBody.Part
    ): Response<CloudinaryResponse>
}

//data class CloudinaryResponse(
//    val url: String
//)
data class CloudinaryResponse(
    val url: String?,        // http
    val secureUrl: String?  // https
) {
    val bestUrl: String?
        get() = secureUrl ?: url
}

fun createCloudinaryService(cloudName: String): CloudinaryApi {
    val retrofit = Retrofit.Builder()
        .baseUrl("https://api.cloudinary.com/v1_1/$cloudName/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()
    return retrofit.create(CloudinaryApi::class.java)
}
