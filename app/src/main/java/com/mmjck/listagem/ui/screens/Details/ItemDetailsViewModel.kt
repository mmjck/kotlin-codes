package com.mmjck.listagem.ui.screens.Details

import android.net.Uri
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.mmjck.listagem.ui.screens.AddItem.MockData
import com.mmjck.listagem.ui.screens.AddItem.TipoSelecionado


class ItemDetailsViewModel (
    savedStateHandle: SavedStateHandle
): ViewModel() {
    val id: Int = 1 // savedStateHandle.get<String>("id").orEmpty()

    private val base = MockData.itens[0]

    // estado editável (usando Compose state no VM)
    var name by mutableStateOf(base?.titulo.orEmpty())
        private set

    var description by mutableStateOf(base?.descricao.orEmpty())
        private set

    var date by mutableStateOf(base?.data.orEmpty())
        private set

    // se o usuário escolher imagem da galeria, guardamos aqui
    var imageUri: Uri? by mutableStateOf(null)
        private set

    // Drawable original do mock (fallback quando não houver URI)
    val imageRes: Int = base?.imagemRes ?: 0

    var selected by mutableStateOf(TipoSelecionado.OPCAO_A)
        private set

    fun onNameChange(s: String) {
        name = s
    }

    fun onDescriptionChange(s: String) {
        description = s
    }

    fun onDateChange(s: String) {
        date = s
    }

    fun onSelect(tipo: TipoSelecionado) {
        selected = tipo
    }

    fun onImagePicked(uri: Uri) {
        imageUri = uri
    }
}
