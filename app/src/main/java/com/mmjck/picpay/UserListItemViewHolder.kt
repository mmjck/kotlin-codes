package com.mmjck.picpay

import android.view.View
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.squareup.picasso.Callback
import com.squareup.picasso.Picasso

class UserListItemViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
    private val nameTextView: TextView = itemView.findViewById(R.id.product_item_name)
    private val usernameTextView: TextView = itemView.findViewById(R.id.product_item_description)
    private val progressBar: ProgressBar = itemView.findViewById(R.id.progress_bar)
    private val picture: ImageView = itemView.findViewById(R.id.picture)

    fun bind(user: User) {
        nameTextView.text = user.name
        usernameTextView.text = user.username
        progressBar.visibility = View.VISIBLE

        Picasso.get().load(
            user.img
        )
            .into(picture, object : Callback {
                override fun onSuccess() {
                    progressBar.visibility = View.GONE
                }

                override fun onError(e: Exception?) {
                    progressBar.visibility = View.GONE
                }
            })
    }
}