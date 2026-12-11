package Unit_1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.cse226.ui.theme.CSE226Theme

class CustomAlertDialog_GymCard : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CSE226Theme {
                Scaffold { innerPadding ->
                    Column(modifier = Modifier.padding(innerPadding)) {
                        GymCard()
                    }
                }
            }
        }
    }
}

@Composable
fun GymCard() {
    var name by remember { mutableStateOf("") }
    var memberId by remember { mutableStateOf("") }
    var planType by remember { mutableStateOf("") }
    var validity by remember { mutableStateOf("") }
    var trainerAssigned by remember { mutableStateOf("") }
    var status by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Gym Card")
        Button(onClick = { status = true }) {
            Text(text = "View/Edit Membership Info")
        }

        if (status) {
            Dialog(onDismissRequest = { status = false }) {
                Card(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 10.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    shape = RoundedCornerShape(9.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp).fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedTextField(
                            value = name,
                            onValueChange = { name = it },
                            label = { Text("Name") }
                        )
                        OutlinedTextField(
                            value = memberId,
                            onValueChange = { memberId = it },
                            label = { Text("Member ID") }
                        )
                        OutlinedTextField(
                            value = planType,
                            onValueChange = { planType = it },
                            label = { Text("Plan Type") }
                        )
                        OutlinedTextField(
                            value = validity,
                            onValueChange = { validity = it },
                            label = { Text("Validity") }
                        )
                        OutlinedTextField(
                            value = trainerAssigned,
                            onValueChange = { trainerAssigned = it },
                            label = { Text("Trainer Assigned") }
                        )
                        Button(onClick = { status = false }) {
                            Text("Close")
                        }
                        Button(onClick = { status = false }) {
                            Text("Save")
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview8() {
    CSE226Theme {
        GymCard()
    }
}
