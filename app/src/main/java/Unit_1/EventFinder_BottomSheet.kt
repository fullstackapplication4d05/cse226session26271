package Unit_1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.BottomSheetScaffold
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.rememberBottomSheetScaffoldState
import androidx.compose.material3.rememberStandardBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.cse226.ui.theme.CSE226Theme
import kotlinx.coroutines.launch

class EventFinder_BottomSheet : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CSE226Theme {
                EventFinder()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EventFinder() {
    val scaffoldState = rememberBottomSheetScaffoldState(
        bottomSheetState = rememberStandardBottomSheetState(
            skipHiddenState = false
        )
    )
    val scope = rememberCoroutineScope()

    var m by remember { mutableStateOf(false) }
    var n by remember { mutableStateOf(false) }
    var o by remember { mutableStateOf(false) }

    BottomSheetScaffold(
        scaffoldState = scaffoldState,
        sheetPeekHeight = 0.dp,
        sheetContent = {
            if (m) {
                Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
                    Text(text = "One World Event Details")
                    Button(onClick = { scope.launch { scaffoldState.bottomSheetState.hide() }; m = false }) {
                        Text(text = "Close")
                    }
                }
            }
            if (n) {
                Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
                    Text(text = "One India Event Details")
                    Button(onClick = { scope.launch { scaffoldState.bottomSheetState.hide() }; n = false }) {
                        Text(text = "Close")
                    }
                }
            }
            if (o) {
                Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
                    Text(text = "Tech Fest Event Details")
                    Button(onClick = { scope.launch { scaffoldState.bottomSheetState.hide() }; o = false }) {
                        Text(text = "Close")
                    }
                }
            }
        }
    ) { innerPadding ->
        Column(modifier = Modifier.fillMaxSize().padding(innerPadding).padding(16.dp)) {
            Text(text = "Event Finder")

            Button(onClick = { 
                m = true; n = false; o = false
                scope.launch { scaffoldState.bottomSheetState.expand() }
            }, modifier = Modifier.fillMaxWidth()) {
                Text(text = "One World")
            }

            Button(onClick = { 
                n = true; m = false; o = false
                scope.launch { scaffoldState.bottomSheetState.expand() }
            }, modifier = Modifier.fillMaxWidth()) {
                Text(text = "One India")
            }

            Button(onClick = { 
                o = true; m = false; n = false
                scope.launch { scaffoldState.bottomSheetState.expand() }
            }, modifier = Modifier.fillMaxWidth()) {
                Text(text = "Tech Fest")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview9() {
    CSE226Theme {
        EventFinder()
    }
}
