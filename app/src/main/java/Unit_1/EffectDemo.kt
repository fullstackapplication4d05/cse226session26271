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
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.produceState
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

class EffectDemoActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CSE226Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(modifier = Modifier.padding(innerPadding)) {
                        FoodListScreenE()
                    }
                }
            }
        }
    }
}

data class FoodItemE(
    val name: String,
    val rating: Double,
    val mealType: List<String>,
    val difficulty: String,
    val cuisine: String
)

data class FoodResponseE(val recipes: List<FoodItemE>)

data class NewsItem(
    val id: Int,
    val title: String,
    val body: String,
    val reactions: Reactions
)

data class Reactions(
    val likes: Int,
    val dislikes: Int
)

data class NewsResponse(
    val posts: List<NewsItem>
)

interface FoodApiE {
    @GET("recipes")
    suspend fun getResponse(): FoodResponseE
}

interface NewsApi {
    @GET("posts")
    suspend fun getTopHeadlines(): NewsResponse
}

object RetroClientE {
    val api: FoodApiE by lazy {
        Retrofit.Builder()
            .baseUrl("https://dummyjson.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(FoodApiE::class.java)
    }
}

object NewsClient {
    val api: NewsApi by lazy {
        Retrofit.Builder()
            .baseUrl("https://dummyjson.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(NewsApi::class.java)
    }
}

@Composable
fun FoodListScreenE() {
    var count by remember { mutableIntStateOf(0) }

    val foodData by produceState<List<FoodItemE>>(initialValue = emptyList()) {
        try {
            value = RetroClientE.api.getResponse().recipes
        } catch (e: Exception) {
            value = emptyList()
        }
    }

    val newsData by produceState<List<NewsItem>>(initialValue = emptyList()) {
        try {
            value = NewsClient.api.getTopHeadlines().posts
        } catch (e: Exception) {
            value = emptyList()
        }
    }

    SideEffect {
        println("Recomposed. Cart count: $count")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Recipes & News", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text(text = "Cart: $count", fontSize = 18.sp)

        Spacer(modifier = Modifier.height(16.dp))

        if (foodData.isEmpty() && newsData.isEmpty()) {
            CircularProgressIndicator()
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                item { Text("Food", style = MaterialTheme.typography.titleLarge) }
                items(foodData) { food ->
                    FoodCard(food) { count++ }
                }

                item {
                    Spacer(modifier = Modifier.height(20.dp))
                    Text("News", style = MaterialTheme.typography.titleLarge)
                }
                items(newsData) { news ->
                    NewsCard(news)
                }
            }
        }
    }
}

@Composable
fun FoodCard(item: FoodItemE, onAdd: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = item.name, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Column {
                    Text("Rating: ${item.rating}")
                    Text("Cuisine: ${item.cuisine}")
                }
                Button(onClick = onAdd) { Text("Add") }
            }
        }
    }
}

@Composable
fun NewsCard(news: NewsItem) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(2.dp),
        colors = CardDefaults.cardColors(MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = news.title, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = news.body, maxLines = 2, fontSize = 14.sp)
            Text(text = "Likes: ${news.reactions.likes}", style = MaterialTheme.typography.labelSmall)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun EffectPreview1() {
    CSE226Theme {
        FoodListScreenE()
    }
}
