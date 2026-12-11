package Unit_1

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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cse226.ui.theme.CSE226Theme
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

class SideEffectActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CSE226Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(modifier = Modifier.padding(innerPadding)) {
                        FoodDemoWithLaunchedEffect()
                    }
                }
            }
        }
    }
}

data class FoodDemoSE(
    val name: String,
    val rating: Double,
    val mealType: List<String>,
    val difficulty: String,
    val cuisine: String
)

data class FoodRecordResponseSE(val recipes: List<FoodDemoSE>)

interface FoodApiDemoSE {
    @GET("recipes")
    suspend fun getResponse(): FoodRecordResponseSE
}

object RetroClientSE {
    val api: FoodApiDemoSE by lazy {
        Retrofit.Builder()
            .baseUrl("https://dummyjson.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(FoodApiDemoSE::class.java)
    }
}

@Composable
fun FoodDemoWithLaunchedEffect() {
    var recipes by remember { mutableStateOf(emptyList<FoodDemoSE>()) }
    var errorMessage by remember { mutableStateOf("") }
    var loading by remember { mutableStateOf(true) }
    var cartCount by remember { mutableIntStateOf(0) }


    SideEffect {
        println("Cart Count changed to: $cartCount")
    }

    LaunchedEffect(Unit) {
        try {
            val response = RetroClientSE.api.getResponse()
            recipes = response.recipes
        } catch (e: Exception) {
            errorMessage = e.message ?: "Unknown error occurred"
        } finally {
            loading = false
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Recipe Finder", fontSize = 30.sp, fontWeight = FontWeight.Bold)
        
        Text(
            text = "Total Items in Cart: $cartCount",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (loading) {
            CircularProgressIndicator()
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Finding Recipes...")
        }

        if (errorMessage.isNotEmpty()) {
            Text(text = errorMessage, color = MaterialTheme.colorScheme.error)
        }

        if (!loading) {
            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(recipes) { recipe ->
                    FoodCardSE(recipe = recipe, onAddToCart = { cartCount++ })
                }
            }
        }
    }
}

@Composable
fun FoodCardSE(recipe: FoodDemoSE, onAddToCart: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = recipe.name,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                Button(onClick = onAddToCart) {
                    Text("Add to Cart")
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row {
                Text(text = "Rating: ${recipe.rating}")
                Spacer(modifier = Modifier.width(16.dp))
                Text(text = "Cuisine: ${recipe.cuisine}")
            }

            Spacer(modifier = Modifier.height(5.dp))

            Text(text = "Difficulty: ${recipe.difficulty}")
            Text(text = "Meal Type: ${recipe.mealType.joinToString(", ")}")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SideEffectPreview() {
    CSE226Theme {
        FoodDemoWithLaunchedEffect()
    }
}
