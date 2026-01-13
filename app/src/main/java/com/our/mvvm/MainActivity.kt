package com.our.mvvm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.our.mvvm.ui.theme.MvvMTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MvvMTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    Counting( )
                }
            }
        }
    }
}

@Composable
fun Counting(myViewModel: MyViewModel = viewModel()){
    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center, modifier = Modifier.fillMaxSize(),) {
        Button(onClick = {
            myViewModel.counter()

        }) { Text("Click Me! ") }
        Text("counting Number - ${myViewModel.count} ")
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MvvMTheme {

    }
}