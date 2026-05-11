package com.example.minigroceryapp

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class CartFragment : Fragment() {

    private lateinit var cartRecycler: RecyclerView
    private lateinit var tvTotal: TextView
    private lateinit var tvItems: TextView
    private lateinit var tvEmpty: TextView
    private lateinit var btnCheckout: Button

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(
            R.layout.fragment_cart,
            container,
            false
        )

        cartRecycler =
            view.findViewById(R.id.cartRecycler)

        tvTotal =
            view.findViewById(R.id.tvTotal)

        tvItems =
            view.findViewById(R.id.tvItems)

        tvEmpty =
            view.findViewById(R.id.tvEmpty)

        btnCheckout =
            view.findViewById(R.id.btnCheckout)

        val adapter = CartAdapter(
            CartManager.cartItems
        )

        cartRecycler.layoutManager =
            LinearLayoutManager(requireContext())

        cartRecycler.adapter = adapter

        updateTotal()

        checkCartEmpty()

        btnCheckout.setOnClickListener {

            startActivity(
                Intent(
                    requireContext(),
                    CheckoutActivity::class.java
                )
            )
        }

        return view
    }

    private fun updateTotal() {

        var total = 0
        var items = 0

        for (item in CartManager.cartItems) {

            total += item.price * item.quantity

            items += item.quantity
        }

        tvTotal.text = "Total: ₹$total"

        tvItems.text = "Items: $items"
    }

    private fun checkCartEmpty() {

        if (CartManager.cartItems.isEmpty()) {

            tvEmpty.visibility = View.VISIBLE

        } else {

            tvEmpty.visibility = View.GONE
        }
    }
}