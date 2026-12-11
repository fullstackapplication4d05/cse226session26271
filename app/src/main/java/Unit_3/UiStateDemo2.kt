package Unit_3//package Unit_3
//
//import android.os.Bundle
//import androidx.activity.ComponentActivity
//import androidx.activity.compose.setContent
//import androidx.activity.enableEdgeToEdge
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.padding
//import androidx.compose.material3.Scaffold
//import androidx.compose.material3.Text
//import androidx.compose.runtime.Composable
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.tooling.preview.Preview
//import Unit_3.ui.theme.CSE226Theme
//import androidx.compose.foundation.layout.Arrangement
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.lazy.LazyColumn
//import androidx.compose.foundation.lazy.items
//import androidx.compose.material3.CircularProgressIndicator
//import androidx.compose.runtime.LaunchedEffect
//import androidx.compose.runtime.getValue
//import androidx.compose.runtime.mutableStateOf
//import androidx.compose.runtime.setValue
//import androidx.compose.ui.unit.dp
//import androidx.lifecycle.ViewModel
//import androidx.lifecycle.viewModelScope
//import androidx.lifecycle.viewmodel.compose.viewModel
//import kotlinx.coroutines.CoroutineScope
//import kotlinx.coroutines.Dispatchers
//import kotlinx.coroutines.launch
//import retrofit2.Retrofit
//import retrofit2.converter.gson.GsonConverterFactory
//import retrofit2.http.GET
//
//class UiStateDemo2 : ComponentActivity() {
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
//        setContent {
//            CSE226Theme {
//                RecipeScreen1()
//            }
//        }
//    }
//}
//
//data class UiStateForRecipe(var isLoading:Boolean=false,
//                            var recipe:List<Recipe1> = emptyList(),
//                            var errMsg:String?=null)
//data class RecipeResponse1(
//    val recipes: List<Recipe>
//)
//
//data class Recipe1(
//    val name: String,
//    val cuisine: String,
//    val difficulty: String,
//    val rating: Double
//)
//
//interface RecipeApi1 {
//    @GET("recipes")
//    suspend fun getRecipes(): RecipeResponse1
//}
//
//class RecipeRepository1 {
//    private val api = Retrofit.Builder()
//        .baseUrl("https://dummyjson.com/")
//        .addConverterFactory(GsonConverterFactory.create())
//        .build()
//        .create(RecipeApi1::class.java)
//
//    suspend fun getRecipes(): List<Recipe> {
//        return api.getRecipes().recipes
//    }
//}
//
//class RecipeViewModel1 : ViewModel() {
//    private val repository = RecipeRepository1()
////    var recipes by mutableStateOf<List<Recipe>>(emptyList())
////        private set
////    var isLoading by mutableStateOf(false)
////        private set
//
//    var uiStateRecipe by mutableStateOf(UiStateForRecipe())
//
//    fun loadRecipes() {
//        uiStateRecipe=uiStateRecipe.copy(isLoading=true, errMsg = " ")
//        CoroutineScope(
//            Dispatchers.IO
//        ).launch {
//            try{
//                val result = repository.getRecipes()
//                uiStateRecipe=uiStateRecipe.copy(isLoading=true, errMsg=" ")
//
//            }
//            catch (e:Exception){
//                uiStateRecipe=uiStateRecipe.copy(isLoading=true,errMsg=" ")
//            }
//        }
//    }
//}
//
//@Composable
//fun RecipeScreen1(
//    viewModel: RecipeViewModel1 = viewModel()
//) {
//    LaunchedEffect(Unit) {
//        viewModel.loadRecipes()
//    }
//
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .padding(20.dp)
//    ) {
//        Text(
//            text = "Food Recipes",
//            modifier = Modifier.padding(bottom = 16.dp)
//        )
//
//        if (viewModel.isLoading) {
//            CircularProgressIndicator()
//        } else {
//            LazyColumn(
//                verticalArrangement = Arrangement.spacedBy(15.dp)
//            ) {
//                items(viewModel.recipes) { recipe1 ->
//                    RecipeItem1(recipe1)
//                }
//            }
//        }
//    }
//}
//
//@Composable
//fun RecipeItem1(recipe: Recipe) {
//    Column(
//        modifier = Modifier.fillMaxWidth()
//    ) {
//        Text(text = recipe.name)
//        Text(text = "Cuisine: ${recipe.cuisine}")
//        Text(text = "Difficulty: ${recipe.difficulty}")
//        Text(text = "Rating: ${recipe.rating}")
//    }
//}
//
//@Preview(showBackground = true)
//@Composable
//fun GreetingPreview4() {
//    CSE226Theme {
//        RecipeScreen1()
//
//    }
//}