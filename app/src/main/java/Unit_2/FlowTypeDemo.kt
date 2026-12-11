package Unit_2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import Unit_2.ui.theme.CSE226Theme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flow

class FlowTypeDemo : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CSE226Theme {
                Scaffold { innerPadding ->
                    Column(modifier = Modifier.padding(innerPadding)) {
                        CallChatDemo()
                    }
                }
            }
        }
    }
}

class MessageModalDemo {
    val sf = MutableStateFlow(true)
    val sharf = MutableSharedFlow<String>()
    val f: Flow<String> = flow {
        delay(2000)
        emit("Hi")
        delay(2000)
        emit("Hello")
        delay(2000)
        emit("How are you")
        delay(2000)
        emit("Any plan for today")
    }
}

@Composable
fun CallChatDemo() {
    val obj = remember { MessageModalDemo() }
    val msg = remember { mutableStateListOf<String>() }
    val m by obj.sf.collectAsState()
    

    ChatDisplay(msg, m, obj)

    if (m) {
        LaunchedEffect(Unit) {
            obj.f.collect { message ->
                msg.add(message)
                obj.sharf.emit("New Message Received")
            }
        }
        
        LaunchedEffect(Unit) {
            obj.f.collect { event ->
                println("Event: $event")
            }
        }
    }
}

@Composable
fun ChatDisplay(msg: List<String>, m: Boolean, obj: MessageModalDemo) {
    Column(modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = "Chat Bot",
            fontWeight = FontWeight.Bold,
            fontSize = 30.sp,
            modifier = Modifier.padding(16.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = if (m)
                "\uD83D\uDFE2 Online"
            else
                "\uD83D\uDD34 Offline"
        )
        Spacer(modifier = Modifier.height(16.dp))

        for (i in msg) {
            Text(text = i)
            println("Displaying: $i")
        }
        
        Spacer(modifier = Modifier.weight(1f))

        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.Bottom
        ) {
            Button(onClick = { obj.sf.value = !obj.sf.value }) {
                Text(if (m) "Go Offline" else "Go Online")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CSE226Theme {
        CallChatDemo()
    }
}


//class MessageModalDemo {
//    val sf = MutableStateFlow(true)
//    val sharf = MutableSharedFlow<String>()
//    val f: Flow<String> = flow {
//        delay(2000)
//        emit("Hi")
//        delay(2000)
//        emit("Hello")
//        delay(2000)
//        emit("How are you")
//        delay(2000)
//        emit("Any plan for today")
//    }
//}
//
//@Composable
//fun callChatDemo() {
//    val obj = remember { MessageModalDemo() }
//    val msg = remember { mutableListOf<String>() }
//    val m by obj.sf.collectAsState()
//    LaunchedEffect(Unit) {
//        obj.f.collect { message ->
//            msg.add(message)
//            obj.sharf.emit("New Message Received")
//
//        }
//    }
//    LaunchedEffect(Unit) {
//        obj.f.collect { event ->
//            println(event)
//
//        }
//
//    }
//}
