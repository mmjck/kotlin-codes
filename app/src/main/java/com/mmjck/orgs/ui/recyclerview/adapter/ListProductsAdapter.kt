package com.mmjck.orgs.ui.recyclerview.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.mmjck.orgs.databinding.ItemProductBinding
import com.mmjck.orgs.model.Product
import java.math.BigDecimal
import java.text.NumberFormat
import java.util.*
import com.mmjck.orgs.R
import com.mmjck.orgs.extensions.tryLoad

class ListProductsAdapter(
    private val context: Context,
    products: List<Product>
) : RecyclerView.Adapter<ListProductsAdapter.ViewHolder>() {

    private val p = products.toMutableList()

    class ViewHolder(private val binding: ItemProductBinding) :
        RecyclerView.ViewHolder(binding.root) {


        private val title = binding.productItemName
        private val description = binding.productItemDescription
        private val price = binding.productItemPrice

        fun vincible(product: Product) {
            title.text = product.name;
            description.text = product.description;

            val formattedCurrency = formatToBRLCurrency(product.value)
            price.text = formattedCurrency

            binding.imageView.tryLoad(product.url)


        }

        private fun formatToBRLCurrency(value: BigDecimal): String? {
            val formatter: NumberFormat = NumberFormat.getCurrencyInstance(Locale("pt", "br"))
            return formatter.format(value)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemProductBinding.inflate(
            LayoutInflater.from(context),
            parent,
            false
        )

        return ViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return p.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val product = p[position]
        holder.vincible(product)
    }

    fun update(_p: List<Product>) {
        this.p.clear()
        this.p.addAll(_p)
        notifyDataSetChanged()
    }
}
