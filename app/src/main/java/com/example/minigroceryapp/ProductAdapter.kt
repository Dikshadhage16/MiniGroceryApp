package com.example.minigroceryapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class ProductAdapter(
    private val productList: MutableList<Product>
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    private var filteredList =
        productList.toMutableList()

    class ProductViewHolder(itemView: View)
        : RecyclerView.ViewHolder(itemView) {

        val imgProduct: ImageView =
            itemView.findViewById(R.id.imgProduct)

        val tvName: TextView =
            itemView.findViewById(R.id.tvName)

        val tvPrice: TextView =
            itemView.findViewById(R.id.tvPrice)

        val btnAdd: Button =
            itemView.findViewById(R.id.btnAdd)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ProductViewHolder {

        val view = LayoutInflater.from(
            parent.context
        ).inflate(
            R.layout.item_product,
            parent,
            false
        )

        return ProductViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ProductViewHolder,
        position: Int
    ) {

        val product = filteredList[position]

        holder.imgProduct.setImageResource(
            product.image
        )

        holder.tvName.text = product.name

        holder.tvPrice.text =
            "₹${product.price}"

        holder.btnAdd.setOnClickListener {

            CartManager.addToCart(product)

            Toast.makeText(
                holder.itemView.context,
                "${product.name} added to cart",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    override fun getItemCount(): Int {

        return filteredList.size
    }

    fun filter(query: String) {

        filteredList =
            if (query.isEmpty()) {

                productList.toMutableList()

            } else {

                productList.filter {

                    it.name.lowercase().contains(
                        query.lowercase()
                    )

                }.toMutableList()
            }

        notifyDataSetChanged()
    }
}