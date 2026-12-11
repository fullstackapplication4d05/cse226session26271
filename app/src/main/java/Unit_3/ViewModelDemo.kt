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
import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

class ViewModelDemo : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CSE226Theme {
                call()
            }
        }
    }
}

class MyModelDemo: ViewModel()
{
    var p by mutableStateOf(60)
        private set
    var a by mutableStateOf(0)
        private set

    fun markPresent(){
        if(a>0){
            a--
            p++
        }
    }
    fun markAbsent(){
        if(p>0){
            p--
            a++
        }
    }
}

@SuppressLint("ViewModelConstructorInComposable")
@Composable
fun call(model:MyModelDemo=viewModel()){
    Column(modifier=Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally){
        Text(text="Attendance")
        Text(text="Present: ${model.p}")
        Text(text="Absent: ${model.a}")
        Button(onClick={model.markPresent()}){
            Text("Mark Present")
        }
        Button(onClick={model.markAbsent()}){
            Text("Mark Absent")
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CSE226Theme {
        call()
    }
}