package com.treinamento.paises.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.ImageLoader
import coil.compose.AsyncImage
import coil.decode.SvgDecoder
import coil.request.ImageRequest
import com.treinamento.paises.data.remote.dto.Pais
import com.treinamento.paises.viewmodel.PaisesViewModel
import okhttp3.OkHttpClient

@Composable
fun PaisesScreen(viewModel: PaisesViewModel = viewModel()) {
    val paises = viewModel.paises

    Box( Modifier.safeDrawingPadding().fillMaxSize() ) {
        if (viewModel.isLoading) {
            CircularProgressIndicator(Modifier.align(Alignment.Center))
        } else {
            LazyVerticalGrid(
                modifier = Modifier.fillMaxSize(),
                columns = GridCells.Fixed(2)
            ) {
                items(paises) { pais ->
                    PaisCard(pais)
                }
            }
        }
    }
}

@Composable
fun PaisCard(pais: Pais) {
    Card(Modifier.padding(10.dp).fillMaxWidth()) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(10.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AsyncImage(
                ImageRequest.Builder(LocalContext.current)
                    .data(pais.flag)
                    .build(),
                null,
                imageLoader = ImageLoader.Builder(LocalContext.current)
                    .okHttpClient {
                        OkHttpClient.Builder()
                            .addInterceptor { chain ->
                                val request = chain.request().newBuilder()
                                    .header("User-Agent", "Android")
                                    .build()
                                chain.proceed(request)
                            }
                            .build()
                    }
                    .components {
                        add(SvgDecoder.Factory())
                    }
                    .build(),
                modifier = Modifier.size(100.dp)
            )
            Text(pais.name)
        }
    }
}