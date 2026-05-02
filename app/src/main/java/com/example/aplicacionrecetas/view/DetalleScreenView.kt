package com.example.aplicacionrecetas.view


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.aplicacionrecetas.viewmodel.RecetasViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetalleScreenView(
    viewModel: RecetasViewModel,
    recetaId: Int,
    alVolver: () -> Unit
) {
    val receta = viewModel.obtenerRecetaPorId(recetaId)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(receta?.nombre ?: "Detalle") },
                navigationIcon = {
                    IconButton(onClick = { alVolver() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->

        if (receta == null) {
            Text("Receta no encontrada")
            return@Scaffold
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
        ) {
            // Foto grande
            AsyncImage(
                model = receta.urlFoto,
                contentDescription = "Foto de ${receta.nombre}",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
            )

            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Categoría
                Text(
                    text = receta.categoria,
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary
                )

                // Ingredientes
                Text("INGREDIENTES", fontWeight = FontWeight.Bold)
                HorizontalDivider()
                receta.ingredientes.forEach { ingrediente ->                //recorre la lista y por cada uno pinta un Text
                    Text("• $ingrediente")
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Pasos
                Text("PASOS", fontWeight = FontWeight.Bold)
                HorizontalDivider()
                receta.pasos.forEachIndexed { indice, paso ->           //ademas de recorres igual, nos devuelve el indice
                    Text("${indice + 1}. $paso")
                }
            }
        }
    }
}