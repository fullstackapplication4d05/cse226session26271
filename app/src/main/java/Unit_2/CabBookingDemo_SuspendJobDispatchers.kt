package Unit_2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import Unit_2.ui.theme.CSE226Theme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull

class CabBookingDemo_SuspendJobDispatchers : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CSE226Theme {
                MyRide()
            }
        }
    }
}

class RideBook {
    val rideStates = MutableStateFlow("Book My Ride")
    val m: StateFlow<String> = rideStates
    var j: Job? = null

    suspend fun searchDriver(): String {
        withContext(Dispatchers.IO) {
            delay(2000)
        }
        return "Raj is the driver for today's Ride"
    }

    suspend fun calculateCharges(): Int {
        withContext(Dispatchers.Default) {
            delay(1000)
        }
        return 250
    }

    suspend fun payNow(): String {
        withContext(Dispatchers.IO) {
            delay(1500)
        }
        return "Payment Successful"
    }

    fun ridebooking(s: CoroutineScope) {
        j?.cancel()
        j = s.launch {
            try {
                rideStates.value = "Searching for the driver"
                val driver = withTimeoutOrNull(5000) {
                    searchDriver()
                }

                if (driver == null) {
                    rideStates.value = "Time out driver is not avail..."
                } else {
                    rideStates.value = driver
                    delay(1000)
                    rideStates.value = "Ride Booked"

                    coroutineScope {
                        launch {
                            repeat(5) {
                                delay(1000)
                                rideStates.value =
                                    "Driver is about to reach by ${5 - it - 1} seconds"
                            }
                            rideStates.value = "Driver Arrived"
                            delay(1000)
                        }
                        launch {
                            calculateCharges()
                        }
                    }
                        rideStates.value="Ride Started..."
                        delay(2000)

                        try{
                            rideStates.value="You have arrived at destination proceed for payment.."
                            delay(1000)
                            rideStates.value="Payment received..."
                        }
                        catch (e:Exception){
                            rideStates.value="Payment Failed.. ${e.message}"
                        }
                        delay(1000)
                        rideStates.value="Ride Completed"
                    }

            } catch (e: Exception) {
                rideStates.value = "Booking Failed"
            }
        }
    }

    fun cancel(){
        j?.cancel()
    }
}

@Composable
fun MyRide() {
    val rideBook = remember { RideBook() }
    val status by rideBook.m.collectAsState()
    val scope = rememberCoroutineScope()

    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = status)
            Spacer(modifier = Modifier.padding(10.dp))
            Button(onClick = {
                rideBook.ridebooking(scope)
            }) {
                Text("Book My Ride")
            }
            Button(onClick={
                rideBook.cancel()
            }){
                Text("Cancel Ride")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview2() {
    CSE226Theme {
        MyRide()
    }
}
