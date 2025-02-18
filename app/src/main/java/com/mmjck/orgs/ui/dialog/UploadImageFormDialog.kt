package com.mmjck.orgs.ui.dialog

import android.content.Context
import android.view.LayoutInflater
import android.widget.ImageView
import com.mmjck.orgs.R

import androidx.appcompat.app.AlertDialog
import com.mmjck.orgs.databinding.ImageFormBinding
import com.mmjck.orgs.extensions.tryLoad

class UploadImageFormDialog(private val context: Context) {

    fun show(
        defaultImage: String? = null,
        whenImageAlreadyLoad: (image: String) -> Unit
    ) {
        ImageFormBinding.inflate(LayoutInflater.from(context))?.apply {
            formButtonUploadImageView.setOnClickListener {
                defaultImage?.let {
                    formImageImageView.tryLoad(it)
                    formImageUrl.setText(it)
                }

                val url = formImageUrl.text.toString()
                formImageImageView.tryLoad(url)


                AlertDialog.Builder(context)
                    .setView(root)
                    .setPositiveButton("Confirmar") { _, _ ->
                        val url = formImageUrl.text.toString()
                        whenImageAlreadyLoad(url)
                    }
                    .setNegativeButton("Cancelar") { _, _ ->
                    }
                    .show()
            }
        }
    }
}