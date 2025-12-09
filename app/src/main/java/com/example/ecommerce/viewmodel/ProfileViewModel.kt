import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ecommerce.repositories.ProfileRepository
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.scopes.ViewModelScoped
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import java.io.File
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val profileRepository: ProfileRepository
) : ViewModel(){

    private val _error = MutableStateFlow<String?>(null)
    private val _profilePhoto = MutableStateFlow<String?>(null)

    private var _profileUrl: MutableStateFlow<String?> = MutableStateFlow<String?>(null)
    val profileUrl: StateFlow<String?> = _profileUrl
    val profilePhoto = _profileUrl
    fun uploadProfileImage(userId: String, filePath: String){
        viewModelScope.launch{
            try {
                val file = File(filePath)

                val uploadedUrl = profileRepository.uploadProfileImage(userId, file.absolutePath)

                _profileUrl.value = uploadedUrl
                _error.value = null

            } catch (e: Exception) {
                _error.value = "Upload failed: ${e.message}"
            }
        }
    }
    fun getUserProfileImage(userId:String){
        viewModelScope.launch {
            try {
                val res = profileRepository.getUserProfileImage(userId)
                _profileUrl.value = res
            } catch (e: Exception) {
                _error.value = "Failed to load profile: ${e.message}"
            }        }
    }
}
