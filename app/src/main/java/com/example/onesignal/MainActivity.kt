package com.example.simplesubscribeapp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // ✅ Directly using Scaffold without theme wrapper
            Scaffold(
                modifier = Modifier.fillMaxSize()
            ) { innerPadding ->
                SubscribeScreen(modifier = Modifier.padding(innerPadding))
            }
        }
    }
}

@Composable
fun SubscribeScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Welcome to the Subscription App!")
        Spacer(modifier = Modifier.height(24.dp))
        Button(onClick = {
            Toast.makeText(context, "Subscribed!", Toast.LENGTH_SHORT).show()
        }) {
            Text(text = "Subscribe")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewSubscribeScreen() {
    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        SubscribeScreen(modifier = Modifier.padding(innerPadding))
    }
}
