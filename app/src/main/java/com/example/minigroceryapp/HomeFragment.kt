package com.example.minigroceryapp

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class HomeFragment : Fragment() {

    lateinit var recyclerView: RecyclerView
    lateinit var etSearch: EditText

    lateinit var adapter: ProductAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        val view = inflater.inflate(
            R.layout.fragment_home,
            container,
            false
        )

        recyclerView = view.findViewById(R.id.recyclerView)
        etSearch = view.findViewById(R.id.etSearch)

        val productList = mutableListOf(

            Product(
                "Fresh Apples",
                120,
                R.drawable.apple
            ),

            Product(
                "Organic Milk",
                60,
                R.drawable.milk
            ),

            Product(
                "Brown Bread",
                40,
                R.drawable.bread
            ),

            Product(
                "Premium Bananas",
                50,
                R.drawable.banana
            ),

            Product(
                "Potato Chips",
                20,
                R.drawable.chips
            )
        )

        adapter = ProductAdapter(productList)

        recyclerView.layoutManager =
            GridLayoutManager(requireContext(), 2)

        recyclerView.adapter = adapter

        // SEARCH WORKING

        etSearch.addTextChangedListener(
            object : TextWatcher {

                override fun beforeTextChanged(
                    s: CharSequence?,
                    start: Int,
                    count: Int,
                    after: Int
                ) {
                }

                override fun onTextChanged(
                    s: CharSequence?,
                    start: Int,
                    before: Int,
                    count: Int
                ) {

                    adapter.filter(
                        s.toString()
                    )
                }

                override fun afterTextChanged(
                    s: Editable?
                ) {
                }
            })

        return view
    }
}