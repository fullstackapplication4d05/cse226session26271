package Unit_5

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import Unit_5.ui.theme.CSE226Theme
import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresPermission
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.tasks.CancellationTokenSource
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.ui.unit.dp
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState
import androidx.compose.runtime.LaunchedEffect

class MapGMS : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CSE226Theme {
                GetPermissionAccessGMS()
            }
        }
    }
}

@Composable
fun GetPermissionAccessGMS() {
    val c = LocalContext.current
    var status by remember { mutableStateOf("Permission Status") }

    val client = remember{
        LocationServices.getFusedLocationProviderClient(c)
    }
    var currentAddress by remember { mutableStateOf("Current Location is") }
    var currentPoint by remember { mutableStateOf<LatLng?>(null) }
    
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

    fun getCurrentLocation() {
        if (ContextCompat.checkSelfPermission(
                c,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED && ContextCompat.checkSelfPermission(
                c,
                Manifest.permission.ACCESS_COARSE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            return
        }

        val ca = CancellationTokenSource()
        client.getCurrentLocation(Priority.PRIORITY_HIGH_ACCURACY, ca.token)
            .addOnSuccessListener { location ->
                if (location != null) {
                    currentPoint = LatLng(location.latitude, location.longitude)
                    currentAddress =
                        "Latitude: ${location.latitude} Longitude: ${location.longitude}"
                }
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
        Text(status)

        Button(onClick = {
            getCurrentLocation()
        }) {
            Text("Get Location")
        }
        Text(currentAddress)
        
        Spacer(modifier = Modifier.height(16.dp))

        if (currentPoint != null) {
            val cameraPositionState = rememberCameraPositionState {
                position = CameraPosition.fromLatLngZoom(currentPoint!!, 15f)
            }
            
            LaunchedEffect(currentPoint) {
                cameraPositionState.position = CameraPosition.fromLatLngZoom(currentPoint!!, 15f)
            }

            GoogleMap(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(320.dp)
                    .padding(horizontal = 16.dp),
                cameraPositionState = cameraPositionState
            ) {
                Marker(
                    state = MarkerState(position = currentPoint!!),
                    title = "You are here",
                    snippet = "Current Location"
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview2() {
    CSE226Theme {
        GetPermissionAccessGMS()
    }
}