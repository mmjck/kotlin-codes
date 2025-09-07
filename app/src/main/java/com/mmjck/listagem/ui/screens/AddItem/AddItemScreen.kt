package com.mmjck.listagem.ui.screens.AddItem

import android.app.Instrumentation.ActivityResult
import android.content.Intent
import android.net.Uri
import android.widget.Space
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.ActivityResultCaller
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.mapSaver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.mmjck.listagem.R
import com.mmjck.listagem.ui.screens.Home.listagem

enum class TipoSelecionado { OPCAO_A, OPCAO_B, OPCAO_C }


// Item da listagem (card)
data class ItemMock(
    val id: String,
    val titulo: String,
    val descricao: String,
    val data: String,
    @DrawableRes val imagemRes: Int
)

// Opção do RadioButton com imagem
data class RadioOptionMock(
    val tipo: TipoSelecionado,
    val label: String,
    @DrawableRes val imageRes: Int
)

object MockData {
    // Troque as imagens pelos seus drawables
    val itens: List<ItemMock> = listOf(
        ItemMock(
            id = "1",
            titulo = "Título 1",
            descricao = "Descrição do primeiro item de exemplo",
            data = "01/09/2025",
            imagemRes = R.drawable.ic_launcher_foreground
        ),
        ItemMock(
            id = "2",
            titulo = "Título 2",
            descricao = "Descrição do segundo item de exemplo",
            data = "02/09/2025",
            imagemRes = R.drawable.ic_launcher_foreground
        ),
        ItemMock(
            id = "3",
            titulo = "Título 3",
            descricao = "Descrição do terceiro item de exemplo",
            data = "03/09/2025",
            imagemRes = R.drawable.ic_launcher_foreground
        )
    )

    val radioOptions: List<RadioOptionMock> = listOf(
        RadioOptionMock(
            tipo = TipoSelecionado.OPCAO_A,
            label = "Opção A",
            imageRes = R.drawable.ic_launcher_foreground
        ),
        RadioOptionMock(
            tipo = TipoSelecionado.OPCAO_B,
            label = "Opção B",
            imageRes = R.drawable.ic_launcher_foreground
        ),
        RadioOptionMock(
            tipo = TipoSelecionado.OPCAO_C,
            label = "Opção C",
            imageRes = R.drawable.ic_launcher_foreground
        )
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddItemScreen (navController: NavController){
    var imageUri by rememberSaveable(stateSaver = UriSaver) { mutableStateOf<Uri?>(null) }
    var name by rememberSaveable { mutableStateOf("") }
    var description by rememberSaveable { mutableStateOf("") }
    val context = LocalContext.current
    var selected by rememberSaveable { mutableStateOf(TipoSelecionado.OPCAO_A) }

    val openImage = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument(),
        onResult = {uri ->
            if(uri != null){
                context.contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION)
                imageUri = uri
            }

        }
    )

    Scaffold (
        topBar = {
            TopAppBar(
                title = {
                    Text("Novo Item") },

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
                    if(imageUri == null) {
                        Text(text = "Nenhuma image selecionada",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurface)
                    }else {

                    AsyncImage(
                        model = imageUri,
                        contentDescription = "Imagem",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                    }

                }

            }

            OutlinedButton(
                onClick = {
                    openImage.launch(arrayOf("image/*"))
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.Add, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text("Escolher imagem da galeria")
            }


            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Nome") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Descrição") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Descrição") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Descrição") },
                modifier = Modifier.fillMaxWidth()
            )
            MockData.radioOptions.forEach { opt ->
                CustomRadioButton(
                    text = opt.label,
                    selected = selected == opt.tipo,
                    imageRes = opt.imageRes
                ) { selected = opt.tipo }
            }
        }

    }
}


@Composable
fun CustomRadioButton(text: String, selected: Boolean,@DrawableRes imageRes: Int,  onClick: () -> Unit,
){
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth()
            .selectable(
                selected = selected,
                onClick = onClick,
                role = Role.RadioButton
            ).padding(vertical = 8.dp)
    ) {
        RadioButton(selected = selected, onClick = null)
        Spacer(Modifier.width(12.dp))

        Image(painter = painterResource(imageRes),
            contentDescription = null,
            modifier = Modifier.size(36.dp),
            contentScale = ContentScale.Crop
        )
        Spacer(Modifier.width(12.dp))
        Text(text)
    }
}

private val UriSaver = run {
    mapSaver<Uri?>(
        save = { uri -> if (uri == null) emptyMap() else mapOf("u" to uri.toString()) },
        restore = { map -> map["u"]?.let { Uri.parse(it.toString()) } }
    )
}