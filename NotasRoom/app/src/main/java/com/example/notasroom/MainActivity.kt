package com.example.notasroom

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.notas.viewModel.NotasViewModelFactory
import com.example.notas.viewModel.NotasViewModel
import com.example.notasroom.data.local.AppDatabase
import com.example.notasroom.data.repository.AlunoRepository
import com.example.notasroom.data.repository.AlunoRepositoryImpl
import com.example.notasroom.ui.theme.NotasRoomTheme
import com.example.notasroom.view.InicioScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val dao = AppDatabase.getDatabase(applicationContext).alunoDao()
        val repository: AlunoRepository = AlunoRepositoryImpl(dao)
        val factory = NotasViewModelFactory(repository)

        setContent {
            NotasRoomTheme {
                val viewModel: NotasViewModel = viewModel(factory = factory)
                InicioScreen(viewModel)
            }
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
    NotasRoomTheme {
        Greeting("Android")
    }
}