package com.example.aplicacionrecetas.view


import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.aplicacionrecetas.model.Receta
import com.example.aplicacionrecetas.viewmodel.RecetasViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreenView(
    viewModel: RecetasViewModel,
    alPulsarReceta: (Int) -> Unit
){
    var textoBusqueda by remember { mutableStateOf("") }

    var categoriaSeleccionada by remember { mutableStateOf("Todas") }

    var desplegableAbierto by remember { mutableStateOf(false) }

    val categorias = listOf("Todas", "Desayuno", "Comida", "Postre", "Masas")

    val recetasFiltradas = viewModel.filtrarRecetas(textoBusqueda, categoriaSeleccionada)



    Scaffold (
        topBar = {
            TopAppBar(
                title = {Text("Mis Recetas Asturianas")}
            )
        }
    ){  innerPadding ->
        Column (
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 12.dp)
        ){
            Spacer(modifier = Modifier.height(8.dp))

            //barra de busqueda
            OutlinedTextField(
                value = textoBusqueda,
                onValueChange = {textoBusqueda = it},
                label = {Text("Buscar receta...")},
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(8.dp))

            //desplegable para las categorias
            ExposedDropdownMenuBox(
                expanded = desplegableAbierto,
                onExpandedChange = {desplegableAbierto = !desplegableAbierto}
            ) {
                OutlinedTextField(
                    value = categoriaSeleccionada,
                    onValueChange = {},
                    readOnly = true,
                    label = {Text("Categoría")},
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = desplegableAbierto)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor(MenuAnchorType.PrimaryEditable, enabled = true)
                )
                ExposedDropdownMenu(
                    expanded = desplegableAbierto,
                    onDismissRequest = {desplegableAbierto = false}
                ) {
                    categorias.forEach { categoria ->
                        DropdownMenuItem(
                            text = {Text(categoria)},
                            onClick = {
                                categoriaSeleccionada = categoria
                                desplegableAbierto = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            //lista recetas ya filtradas
            LazyColumn (
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(vertical = 8.dp)
            ){
                items(recetasFiltradas){ receta ->
                    TarjetaReceta(
                        receta = receta,
                        alPulsar = {alPulsarReceta(receta.id)}
                    )
                }
            }






        }

    }

}

@Composable
fun TarjetaReceta(
    receta: Receta,
    alPulsar: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { alPulsar() },
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFE1BEE7)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Foto de la receta
            AsyncImage(
                model = receta.urlFoto,
                contentDescription = "Foto de ${receta.nombre}",
                modifier = Modifier.size(80.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(
                    text = receta.nombre,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = receta.categoria,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}
