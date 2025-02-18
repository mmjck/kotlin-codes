package com.mmjck.orgs.ui.activity

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.mmjck.orgs.dao.ProductDao
import com.mmjck.orgs.databinding.ActivityFormProductBinding
import com.mmjck.orgs.extensions.tryLoad
import com.mmjck.orgs.model.Product
import com.mmjck.orgs.ui.dialog.UploadImageFormDialog
import java.math.BigDecimal

class FormProductMainActivity : AppCompatActivity() {

    private val binding by lazy {
        ActivityFormProductBinding.inflate(layoutInflater)
    }

    private var url: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        configureSaveButton()
        configureDialog()
    }

    private fun configureDialog() {
        binding.activityFormProductImage.setOnClickListener {
            UploadImageFormDialog(this).show (url){
                binding.activityFormProductImage.tryLoad(it)
            }
        }
    }

    private fun configureSaveButton() {
        val btn = binding.activityFormProductSaveBtn
        val productDao = ProductDao()
        btn.setOnClickListener {

            val product = createProduct()
            productDao.add(product)
            finish()
        }
    }

    private fun createProduct(): Product {
        val fieldName = binding.activityFormProductName
        val name = fieldName.text.toString()

        val fieldDescription = binding.activityFormProductDescription
        val description = fieldDescription.text.toString()

        val fieldPrice = binding.activityFormProductPrice
        val price = fieldPrice.text.toString()

        return Product(
            name = name,
            description = description,
            value = if (price.isBlank()) {
                BigDecimal.ZERO
            } else {
                BigDecimal(price)
            },
            url = url
        )
    }


}