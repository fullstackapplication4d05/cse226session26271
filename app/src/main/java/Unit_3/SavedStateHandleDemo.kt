package Unit_3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import Unit_3.ui.theme.CSE226Theme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.ui.Alignment
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

class SavedStateHandleDemo : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CSE226Theme {


                }
            }
        }
    }


class RestoreState(val savedStateVar : SavedStateHandle) : ViewModel(){
    var count : Int
        get() = savedStateVar["count"] ?: 0
        set(value){
            savedStateVar["count"] = value
        }
    fun incrVar(){
        count++
    }
}

@Composable
fun callVar(viewModel : RestoreState = viewModel()){
    Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
        ){
        Text(text="Count of the variable is ${viewModel.count}")
        Button(onClick={
            viewModel.incrVar()
        }){
            Text("Increment var")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview4() {
    CSE226Theme {
        callVar(viewModel = RestoreState(SavedStateHandle()))
    }
}