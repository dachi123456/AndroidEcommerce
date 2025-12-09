import android.content.Context
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.ecommerce.viewmodel.AuthViewModel
import com.example.ecommerce.viewmodel.ThemeViewModel
import java.io.File

fun uriToFile(context: Context, uri: Uri): File {
    val inputStream = context.contentResolver.openInputStream(uri) ?: return File("")
    val tempFile = File(context.cacheDir, "upload_${System.currentTimeMillis()}.jpg")
    inputStream.use { input -> tempFile.outputStream().use { output -> input.copyTo(output) } }
    return tempFile
}

@Composable
fun ProfilePage(
    modifier: Modifier = Modifier,
    authViewModel: AuthViewModel = viewModel(),
    profileViewModel: ProfileViewModel = viewModel(),
    themeViewModel: ThemeViewModel,
    navController: NavController
) {
    val context = LocalContext.current
    val userId = authViewModel.currentUser?.uid

    // collect Firestore profile URL
    val firestoreProfileUrl by profileViewModel.profileUrl.collectAsState()

    // imageUrl for newly uploaded photo
    var uploadedImageUrl by remember { mutableStateOf<String?>(null) }

    // Combined image URL: uploaded photo takes priority
    val imageToShow by remember(uploadedImageUrl, firestoreProfileUrl) {
        derivedStateOf {
            (uploadedImageUrl ?: firestoreProfileUrl)?.replace("http://", "https://")
        }
    }

    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        uri?.let {
            val file = uriToFile(context, it)
            userId?.let { id ->
                profileViewModel.uploadProfileImage(id, file.absolutePath) { success, url ->
                    if (success && url != null) {
                        uploadedImageUrl = url
                        Toast.makeText(context, "Uploaded", Toast.LENGTH_SHORT).show()
                    } else {
                        Toast.makeText(context, "Upload failed", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }

    LaunchedEffect(userId) {
        userId?.let { profileViewModel.getUserProfileImage(it) }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(if(themeViewModel.bgToggle) themeViewModel.DarkBg else Color.White)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(112.dp)
                    .clip(CircleShape)
                    .border(2.dp, MaterialTheme.colorScheme.primary, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                if (!imageToShow.isNullOrEmpty()) {
                    AsyncImage(
                        model = imageToShow,
                        contentDescription = "Profile Image",
                        modifier = Modifier.fillMaxSize()
                            .border(2.dp, MaterialTheme.colorScheme.primary, CircleShape)
                    )
                } else {
                    Icon(
                        imageVector = Icons.Filled.AccountCircle,
                        contentDescription = "Default Profile Icon",
                        modifier = Modifier.fillMaxSize(),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { launcher.launch("image/*") },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Choose Photo")
            }

            Spacer(modifier = Modifier.height(24.dp))


            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Dark Mode", modifier = Modifier.weight(1f))
                Switch(
                    checked = themeViewModel.bgToggle,
                    onCheckedChange = { themeViewModel.toggleBg() }
                )
            }

        }

        Button(
            onClick = { authViewModel.signOut() },
            modifier = Modifier.fillMaxWidth()
                .padding(
                    bottom = 100.dp
                ),
            colors = ButtonDefaults.buttonColors(Color.Red)

        ) {
            Text(
                text = "Log out"
            )
        }
    }
}
