package Unit_5

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text

import Unit_5.ui.theme.CSE226Theme

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.location.Geocoder
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview

import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat

import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.tasks.CancellationTokenSource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker
import java.io.IOException
import java.util.Locale
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Marker as GoogleMapMarker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState
import androidx.compose.runtime.LaunchedEffect


class GeocodingAndReverseCoding : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CSE226Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LocationDemo(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun LocationDemo(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val client = remember {
        LocationServices.getFusedLocationProviderClient(context)
    }
    val scope = rememberCoroutineScope()
    var addressInput by remember { mutableStateOf("") }
    var currentPoint by remember { mutableStateOf<GeoPoint?>(null) }
    var resultText by remember { mutableStateOf("No location selected") }
    var status by remember { mutableStateOf("Request location permission") }
    fun hasPermission(): Boolean {
        return ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED ||
                ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                ) == PackageManager.PERMISSION_GRANTED
    }
    val permissionLauncher =
        rememberLauncherForActivityResult(
            ActivityResultContracts.RequestMultiplePermissions()
        ) { permissions ->

            if (permissions.values.any { it }) {
                status = "Location permission granted"
            } else {
                status = "Location permission denied"
            }
        }
    suspend fun reverseGeocode(point: GeoPoint): String {
        return withContext(Dispatchers.IO) {
            try {
                @Suppress("DEPRECATION")
                val results = Geocoder(
                    context,
                    Locale.getDefault()
                ).getFromLocation(
                    point.latitude,
                    point.longitude,
                    1
                )

                if (!results.isNullOrEmpty()) {
                    results[0].getAddressLine(0)
                        ?: "Address not available"
                } else {
                    "No address found for these coordinates"
                }

            } catch (e: IOException) {
                "Geocoding service unavailable. Please try again."
            } catch (e: Exception) {
                "Error: ${e.localizedMessage}"
            }
        }
    }

    fun searchAddress() {

        if (addressInput.isBlank()) {
            resultText = "Please enter an address"
            return
        }

        scope.launch {
            resultText = "Searching address..."

            withContext(Dispatchers.IO) {
                try {
                    @Suppress("DEPRECATION")
                    val geocoder = Geocoder(context, Locale.getDefault())
                    val results = geocoder.getFromLocationName(addressInput, 1)

                    withContext(Dispatchers.Main) {
                        if (!results.isNullOrEmpty()) {
                            val location = results[0]
                            currentPoint = GeoPoint(location.latitude, location.longitude)
                            resultText = "Latitude: ${location.latitude}\nLongitude: ${location.longitude}"
                        } else {
                            resultText = "Address not found."
                        }
                    }
                } catch (e: IOException) {
                    withContext(Dispatchers.Main) {
                        resultText = "Geocoding service unavailable. Please check your internet connection and try again."
                    }
                } catch (e: Exception) {
                    withContext(Dispatchers.Main) {
                        resultText = "Error: ${e.localizedMessage}"
                    }
                }
            }
        }
    }



    fun getCurrentLocation() {

        if (!hasPermission()) {
            status = "Please grant location permission first"
            return
        }

        try {
            val tokenSource = CancellationTokenSource()

            client.getCurrentLocation(
                Priority.PRIORITY_HIGH_ACCURACY,
                tokenSource.token
            ).addOnSuccessListener { location ->

                if (location != null) {

                    val point = GeoPoint(
                        location.latitude,
                        location.longitude
                    )

                    currentPoint = point

                    status = "Current location fetched"

                    scope.launch {
                        resultText = reverseGeocode(point)
                    }

                } else {
                    status = "Location unavailable. Enable device location."
                }

            }.addOnFailureListener {
                status = "Unable to fetch location"
            }

        } catch (e: SecurityException) {
            status = "Location permission required"
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text(
            text = "Geocoding and Reverse Geocoding",
            style = MaterialTheme.typography.titleLarge
        )


        Button(
            onClick = {
                permissionLauncher.launch(
                    arrayOf(
                        Manifest.permission.ACCESS_FINE_LOCATION,
                        Manifest.permission.ACCESS_COARSE_LOCATION
                    )
                )
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Request Location Permission")
        }

        Text(text = status)

        Button(
            onClick = { getCurrentLocation() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Get Current Location")
        }

        HorizontalDivider()



        Text(
            text = "1. Geocoding",
            style = MaterialTheme.typography.titleMedium
        )

        Text("Enter an address to find its latitude and longitude.")

        OutlinedTextField(
            value = addressInput,
            onValueChange = { addressInput = it },
            label = { Text("Enter Address") },
            placeholder = { Text("Example: Golden Temple, Amritsar") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = { searchAddress() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Convert Address to Coordinates")
        }

        HorizontalDivider()



        Text(
            text = "2. Reverse Geocoding",
            style = MaterialTheme.typography.titleMedium
        )

        Text(
            text = "Fetch your current location and convert its coordinates into a readable address."
        )

        Button(
            onClick = {

                val point = currentPoint

                if (point != null) {
                    scope.launch {
                        resultText = reverseGeocode(point)
                    }
                } else {
                    resultText = "First fetch your current location."
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Convert Coordinates to Address")
        }

        HorizontalDivider()

        Text(
            text = "Result",
            style = MaterialTheme.typography.titleMedium
        )

        Text(
            text = resultText,
            style = MaterialTheme.typography.bodyMedium
        )

        Text(
            text = "Map View",
            style = MaterialTheme.typography.titleMedium
        )

        if (currentPoint != null) {
            val latLng = LatLng(currentPoint!!.latitude, currentPoint!!.longitude)
            val cameraPositionState = rememberCameraPositionState {
                position = CameraPosition.fromLatLngZoom(latLng, 15f)
            }
            
            LaunchedEffect(currentPoint) {
                cameraPositionState.position = CameraPosition.fromLatLngZoom(latLng, 15f)
            }

            GoogleMap(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(320.dp),
                cameraPositionState = cameraPositionState
            ) {
                GoogleMapMarker(
                    state = MarkerState(position = latLng),
                    title = "Selected Location",
                    snippet = resultText
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview4() {
    CSE226Theme {
        LocationDemo()
    }
}