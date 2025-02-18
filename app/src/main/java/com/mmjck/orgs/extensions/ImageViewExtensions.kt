package com.mmjck.orgs.extensions;

import android.widget.ImageView
import coil.load
import com.mmjck.orgs.R

fun ImageView.tryLoad(url: String? = null) {
    load(
        url
    ) {
        fallback(R.drawable.imagem_padrao)
        error(R.drawable.imagem_padrao)
        placeholder(R.drawable.placeholder)
    }
}