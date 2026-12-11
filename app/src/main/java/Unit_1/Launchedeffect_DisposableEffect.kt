package Unit_1

import android.media.AudioManager
import android.media.ToneGenerator
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.cse226.ui.theme.CSE226Theme


class Launchedeffect_Activity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FoodFinderCall()
        }
    }
}

@Composable
fun FoodFinderCall() {
    var tracking by remember{mutableStateOf(false)}
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Button(onClick = { tracking = !tracking }) {
            if (tracking) Text("Stop Tracking") else Text("Start Tracking")
        }

        if (tracking) {
            CallDisposeEffect()
        }
    }
}

@Composable
fun CallDisposeEffect() {
    DisposableEffect(Unit) {
        val s = ToneGenerator(AudioManager.STREAM_NOTIFICATION, 100)
        s.startTone(ToneGenerator.TONE_CDMA_HIGH_L, 2000)

        onDispose {
            s.stopTone()
            s.release()
            val e = ToneGenerator(AudioManager.STREAM_NOTIFICATION, 100)
            e.startTone(ToneGenerator.TONE_PROP_BEEP2, 2000)
            e.release()
        }
    }
}
@Preview(showBackground = true)
@Composable
fun SideEffectPreview1() {
    CSE226Theme {
        FoodFinderCall()
    }
}

