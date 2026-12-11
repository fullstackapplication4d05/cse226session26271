package Unit_5

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import Unit_5.ui.theme.CSE226Theme
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import android.Manifest
import android.content.pm.PackageManager
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.core.content.ContextCompat

class MapPermissionRequestDemo : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CSE226Theme {
                GetPermissionAccess()
            }
        }
    }
}

@Composable
fun GetPermissionAccess() {
    val c = LocalContext.current
    var status by remember { mutableStateOf("Permission Status") }
    val reqLauncher =
        rememberLauncherForActivityResult(contract = ActivityResultContracts.RequestMultiplePermissions())
        { permissions ->
            val fl = permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true
            val cl = permissions[Manifest.permission.ACCESS_COARSE_LOCATION] == true
            status = when {
                fl -> "Fine Location Granted"
                cl -> "Coarse Location Granted"
                else -> "Access Denied"
            }
        }
    Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center,horizontalAlignment = Alignment.CenterHorizontally ) {
        val fg = ContextCompat.checkSelfPermission(c, Manifest.permission.ACCESS_FINE_LOCATION) ==
                PackageManager.PERMISSION_GRANTED
        val cg = ContextCompat.checkSelfPermission(c, Manifest.permission.ACCESS_COARSE_LOCATION) ==
                PackageManager.PERMISSION_GRANTED

        Button(onClick = {
            if (fg || cg) {
                status = if (fg) {
                    "Fine Location is already granted"
                } else {
                    "Coarse Location is already granted"

                }
            } else {
                reqLauncher.launch(
                    arrayOf(
                        Manifest.permission.ACCESS_FINE_LOCATION,
                        Manifest.permission.ACCESS_COARSE_LOCATION
                    )
                )
            }

        }) {
            Text("Request Location Permission")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview11() {
    CSE226Theme {
        GetPermissionAccess()
    }
}