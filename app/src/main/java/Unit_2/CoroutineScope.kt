package Unit_2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.cse226.ui.theme.CSE226Theme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class CoroutineScope : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CSE226Theme {
                FoodDelivery()
            }
        }
    }
}

@Composable
fun FoodDelivery() {
    val scope = rememberCoroutineScope()
    var isAccepted by remember { mutableStateOf(false) }
    var isPrepared by remember { mutableStateOf(false) }
    var isPacked by remember { mutableStateOf(false) }
    var isDelivered by remember { mutableStateOf(false) }

    Scaffold { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (isAccepted) {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = null,
                    modifier = Modifier.size(64.dp)
                )
                Text("Order Accepted")
                Spacer(modifier = Modifier.height(16.dp))
            }

            if (isPrepared) {
                Icon(
                    imageVector = Icons.Default.Restaurant,
                    contentDescription = null,
                    modifier = Modifier.size(64.dp)
                )
                Text("Order Prepared")
                Spacer(modifier = Modifier.height(16.dp))
            }

            if (isPacked) {
                Icon(
                    imageVector = Icons.Default.ShoppingCart,
                    contentDescription = null,
                    modifier = Modifier.size(64.dp)
                )
                Text("Order Packed")
                Spacer(modifier = Modifier.height(16.dp))
            }

            if (isDelivered) {
                Icon(
                    imageVector = Icons.Default.LocalShipping,
                    contentDescription = null,
                    modifier = Modifier.size(64.dp)
                )
                Text("Order Delivered")
                Spacer(modifier = Modifier.height(16.dp))
            }

            Button(onClick = {
                scope.launch {
                    isAccepted = false
                    isPrepared = false
                    isPacked = false
                    isDelivered = false

                    delay(1000)
                    isAccepted = true
                    delay(2000)
                    isPrepared = true
                    delay(2000)
                    isPacked = true
                    delay(2000)
                    isDelivered = true
                }
            }) {
                Text("Place Order")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview5() {
    CSE226Theme {
        FoodDelivery()
    }
}
