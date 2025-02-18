package com.mmjck.orgs.ui.activity

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import com.mmjck.orgs.R
import com.mmjck.orgs.dao.ProductDao
import com.mmjck.orgs.databinding.ActivityListProductBinding
import com.mmjck.orgs.extensions.tryLoad
import com.mmjck.orgs.ui.dialog.UploadImageFormDialog
import com.mmjck.orgs.ui.recyclerview.adapter.ListProductsAdapter

class ListProductActivity : AppCompatActivity() {

    private val  binding by lazy {
        ActivityListProductBinding.inflate(layoutInflater)
    }

    private val dao = ProductDao()


    private val adapter = ListProductsAdapter(
        context = this, products = dao.getAll()
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(binding.root)
        configureRecyclerView()
        configureFab()
    }

    override fun onResume() {
        super.onResume()
        adapter.update(dao.getAll())
    }

    private fun configureRecyclerView(){
        val recyclerView = binding.activityProductListRecyclerView
        recyclerView.adapter = recyclerView.adapter
    }

    private fun configureFab(){
        binding.activityProductListFab.setOnClickListener {
            val intent = Intent(this, FormProductMainActivity::class.java)
            startActivity(intent)
        }
    }
}