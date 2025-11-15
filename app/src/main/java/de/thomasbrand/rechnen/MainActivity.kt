package de.thomasbrand.rechnen

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import de.thomasbrand.rechnen.add.ui.theme.AddTheme
import kotlin.math.max
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AddTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(), contentWindowInsets =
                        WindowInsets(0, 0, 0, 0)
                ) { innerPadding ->
                    Add(innerPadding = innerPadding)
                }
            }
        }
    }
}

@Composable
fun Add(innerPadding: PaddingValues) {
    var summand1 by remember { mutableIntStateOf(0) }
    var summand2 by remember { mutableIntStateOf(Random.nextInt(1, 11)) }
    var input by remember { mutableStateOf("") }
    var score by remember { mutableIntStateOf(0) }
    var isCorrectInput: Boolean? by remember { mutableStateOf(null) }
    val focusRequester = remember { FocusRequester() }

    LaunchedEffect(isCorrectInput) {
        if (isCorrectInput == null) {
            focusRequester.requestFocus()
        }
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceEvenly,
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
            .imePadding() // This is the key: adds padding when the keyboard is open
            .padding(horizontal = 24.dp)
    ) {
        Text(
            text = "$score \uD83C\uDFC6",
            color = Color.Gray
        )
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "$summand1 + $summand2 = "
            )
            OutlinedTextField(value = input, onValueChange = {
                input = it
                isCorrectInput = null
            }, enabled = isCorrectInput != true, modifier = Modifier.focusRequester(focusRequester))
        }
        ElevatedButton(
            onClick = {
                val wasCorrectInput = isCorrectInput
                if (null == wasCorrectInput || !wasCorrectInput) {
                    isCorrectInput = try {
                        input.toInt() == summand1 + summand2
                    } catch (e: NumberFormatException) {
                        false
                    }
                    if (isCorrectInput == true) {
                        score++
                    }
                } else {
                    summand1 = Random.nextInt(0,  max(5, score))
                    summand2 = Random.nextInt(1, 11)
                    isCorrectInput = null
                    input = ""
                }
            },
            colors = ButtonDefaults.elevatedButtonColors(
                containerColor = Color(0xFF87CEFA), // Or a custom Color(0xFF87CEEB)
                contentColor = Color.Black // Optional: set a contrasting text color
            )
        ) {
            Text(
                text = when (isCorrectInput) {
                    null -> "\uD83E\uDD14"
                    false -> "\uD83E\uDD2A"
                    true -> "\uD83E\uDD73"
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AddPreview() {
    AddTheme {
        Add(innerPadding = PaddingValues())
    }
}
