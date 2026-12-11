package Unit_6

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.cse226.ui.theme.CSE226Theme

class CartCalculatorTest : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CSE226Theme {
                ShoppingCartScreen()
            }
        }
    }
}


@Composable
fun ShoppingCartScreen() {

    var quantity by remember { mutableIntStateOf(0) }

    val cartAmount = quantity * 500

    Column(
        modifier = Modifier.padding(24.dp)
    ) {

        Text("Product: Android Book")

        Text("Price: ₹500")

        Button(
            onClick = { quantity++ }
        ) {
            Text("Add to Cart")
        }

        Text(
            text = "Cart Amount: ₹$cartAmount"
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview10() {
    CSE226Theme {
        ShoppingCartScreen()
    }
    }
}