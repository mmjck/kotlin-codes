package com.mmjck.listagem.ui.screens.Details

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.mmjck.listagem.ui.screens.AddItem.CustomRadioButton
import com.mmjck.listagem.ui.screens.AddItem.MockData

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ItemDetailsScreen (navController: NavController, vm: ItemDetailsViewModel){
    Scaffold (
        topBar = {
            TopAppBar(
                title = { Text("Editar item") },
                    navigationIcon = {
                    IconButton(onClick = {
                        navController.popBackStack()
                    }) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Voltar")
                    }
                }
            )
        }
    ) {innerPadding ->
        val scroll = rememberScrollState()

        Column (modifier = Modifier
            .padding(innerPadding)
            .padding(16.dp)
            .verticalScroll(scroll)
            .fillMaxSize(), verticalArrangement = Arrangement.spacedBy(16.dp)){
            Card (
                modifier = Modifier.fillMaxWidth()
                    .height(180.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(2.dp)
            ){
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center){
                    if(vm.imageUri == null) {
                        Text(
                            text = "Sem imagem",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }else {

                        AsyncImage(
                            model = vm.imageUri,
                            contentDescription = "Imagem",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    }

                }

            }

//            OutlinedButton(
//                onClick = {
//                    openImage.launch(arrayOf("image/*"))
//                },
//                modifier = Modifier.fillMaxWidth()
//            ) {
//                Icon(Icons.Default.Add, contentDescription = null)
//                Spacer(Modifier.width(8.dp))
//                Text("Escolher imagem da galeria")
//            }


            OutlinedTextField(
                value = vm.name,
                onValueChange = vm::onNameChange,
                label = { Text("Nome") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = vm.description,
                onValueChange = vm::onDescriptionChange,
                label = { Text("Descrição") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = vm.date,
                onValueChange = vm::onDateChange,
                label = { Text("Data (ex: 01/09/2025)") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Button(onClick = {},
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(10.dp)) {
                    Text(text = "Salvar")
            }
        }


    }
}