package com.example.latihan_crud

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.latihan_crud.ui.navigation.AppNavigation
import com.example.latihan_crud.ui.theme.Latihan_CRUDTheme
import com.example.latihan_crud.viewmodel.TaskViewModel

class MainActivity : ComponentActivity() {

    private val viewModel = TaskViewModel() //  buat instance

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            AppNavigation(viewModel) //  kirim ke navigation
        }
    }
}


@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Latihan_CRUDTheme {
        Greeting("Android")
    }
}