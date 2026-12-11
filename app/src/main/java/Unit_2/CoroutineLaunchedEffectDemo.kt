package Unit_2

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
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cse226.ui.theme.CSE226Theme
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

class CoroutineLaunchedEffectDemo : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CSE226Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(modifier = Modifier.padding(innerPadding)) {
                        FoodDemo1()
                    }
                }
            }
        }
    }
}

data class FoodDemo(
    val name: String,
    val rating: Double,
    val mealType: List<String>,
    val difficulty: String,
    val cuisine: String
)

data class FoodRecordResponse(val recipes: List<FoodDemo>)

interface FoodApiDemo {
    @GET("recipes")
    suspend fun getResponse(): FoodRecordResponse
}

object RetroClient {
    val api: FoodApiDemo by lazy {
        Retrofit.Builder()
            .baseUrl("https://dummyjson.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(FoodApiDemo::class.java)
    }
}

@Composable
fun FoodDemo1() {
    var recipes by remember { mutableStateOf(emptyList<FoodDemo>()) }
    var errorMessage by remember { mutableStateOf("") }
    var loading by remember { mutableStateOf(false) }
    var cartCount by remember { mutableStateOf(0) }

    val scope = rememberCoroutineScope()


    SideEffect {
        println("Cart updated! Current count: $cartCount")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Recipe Finder", fontSize = 30.sp, fontWeight = FontWeight.Bold)
        
        Text(
            text = "Items in Cart: $cartCount",
            fontSize = 18.sp,

        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            scope.launch {
                loading = true
                errorMessage = ""
                try {
                    val response = RetroClient.api.getResponse()
                    recipes = response.recipes
                } catch (e: Exception) {
                    errorMessage = e.message ?: "Unknown error occurred"
                } finally {
                    loading = false
                }
            }
        }) {
            Text(text = "Get Recipes")
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (loading) {
            CircularProgressIndicator()
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Finding Recipes...")
        }

        if (errorMessage.isNotEmpty()) {
            Text(text = errorMessage)
        }

        if (!loading) {
            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(recipes) { recipe ->
                    FoodCardcall(recipe, onAddToCart = { cartCount++ })
                }
            }
        }
    }
}

@Composable
fun FoodCardcall(recipe: FoodDemo, onAddToCart: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = recipe.name,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Column {
                    Row {
                        Text(text = "Rating: ${recipe.rating}")
                        Spacer(modifier = Modifier.width(16.dp))
                        Text(text = "Cuisine: ${recipe.cuisine}")
                    }

                    Spacer(modifier = Modifier.height(5.dp))

                    Text(text = "Difficulty: ${recipe.difficulty}")
                    Text(text = "Type: ${recipe.mealType.joinToString(", ")}")
                }
                
                Button(onClick = onAddToCart) {
                    Text("Add")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview7() {
    CSE226Theme {
        FoodDemo1()
    }
}
