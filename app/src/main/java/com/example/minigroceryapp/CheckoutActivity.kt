package com.example.minigroceryapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class CheckoutActivity : AppCompatActivity() {

    lateinit var etAddress: EditText
    lateinit var radioGroup: RadioGroup
    lateinit var btnPlaceOrder: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_checkout)

        etAddress = findViewById(R.id.etAddress)
        radioGroup = findViewById(R.id.radioGroup)
        btnPlaceOrder = findViewById(R.id.btnPlaceOrder)

        btnPlaceOrder.setOnClickListener {

            val address = etAddress.text.toString()

            if(address.isEmpty()) {

                Toast.makeText(
                    this,
                    "Enter Address",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                startActivity(
                    Intent(
                        this,
                        SuccessActivity::class.java
                    )
                )
            }
        }
    }
}