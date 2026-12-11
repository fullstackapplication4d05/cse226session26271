package Unit_3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import Unit_3.ui.theme.CSE226Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CSE226Theme {
                CallFood()
            }
        }
    }
}

class MyModelFood : ViewModel() {
    var totalItems by mutableIntStateOf(0)
        private set

    fun addItem() {
        totalItems++
    }

    fun removeItem() {
        if (totalItems > 0) {
            totalItems--
        }
    }
}

@Composable
fun CallFood(model: MyModelFood = viewModel()) {
    Scaffold(
        topBar = {
            Text(text = "Food Cart")
        }
    ) { padding ->
        Column(
            modifier = Modifier.padding(padding)
        ) {
            FoodItemCard("Pizza", model.totalItems, { model.addItem() }, { model.removeItem() })
            FoodItemCard("Burger", model.totalItems, { model.addItem() }, { model.removeItem() })

            Button(onClick = {}) {
                Text(text = "Order Now (${model.totalItems} Items)")
            }
        }
    }
}

@Composable
fun FoodItemCard(name: String, quantity: Int, onAdd: () -> Unit, onRemove: () -> Unit) {
    Card {
        Row {
            Text(text = name)

            Row {
                IconButton(onClick = onRemove) {
                    Icon(imageVector = Icons.Default.Remove, contentDescription = "Decrease")
                }
                Text(text = "$quantity")
                IconButton(onClick = onAdd) {
                    Icon(imageVector = Icons.Default.Add, contentDescription = "Increase")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview2() {
    CSE226Theme {
        CallFood()
    }
}
