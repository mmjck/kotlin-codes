package com.mmjck.listagem.ui.screens.Home

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.mmjck.listagem.R
import com.mmjck.listagem.ui.theme.navigation.Route

data class Item(
    val title: String,
    val description: String,
    val image: Int,
    val createdAt: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun listagem(navController: NavController){
    val dados = listOf(
        Item("Título 1", "Descrição do primeiro item", R.drawable.ic_launcher_foreground, "01/09/2025"),
        Item("Título 2", "Descrição do segundo item", R.drawable.ic_launcher_foreground, "01/09/2025"),
        Item("Título 3", "Descrição do terceiro item", R.drawable.ic_launcher_foreground, "01/09/2025")
    )

    LazyColumn (
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(dados) { item ->
            Card(
                onClick = {
                    navController.navigate(Route.Details.build(id = 1)) {
                        launchSingleTop = true
                    }
                },
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
                    modifier = Modifier
                    .fillMaxWidth()
                        .height(150.dp),

                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Row (
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ){
                    Image(painter = painterResource(id = item.image), contentDescription = null, modifier = Modifier.size(64.dp).padding(end = 16.dp))
                    Column {
                        Text(
                            text = item.title,
                            style = MaterialTheme.typography.titleMedium
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = item.description,
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Text(
                            text = "Data de criação: ${item.createdAt}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }

            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun homeScreen(navController: NavController){
    Scaffold (
        floatingActionButton =  {
            FloatingActionButton(onClick = {
                navController.navigate(Route.AddItem.path)
            }){
                Row (verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(horizontal = 6.dp)
                ){
                    Text(
                        text = "Novo item",
                        modifier = Modifier.padding(16.dp)
                    )
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Adicionar"
                    )
                }

            }
        },
        topBar = {
            TopAppBar(
                title = { Text("Início") },
                actions = {
                    IconButton(onClick =  {

                    }) {
                        Icon(Icons.Filled.MoreVert, contentDescription = "Menu")
                    }
                }
            )
        }
    ){ innerPadding ->
        Column (modifier = Modifier.padding(innerPadding)){
            listagem(navController)
        }

    }
}

