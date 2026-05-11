package com.example.minigroceryapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class SuccessActivity : AppCompatActivity() {

    lateinit var tvOrderId: TextView
    lateinit var btnHome: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_success)

        tvOrderId = findViewById(R.id.tvOrderId)
        btnHome = findViewById(R.id.btnHome)

        val randomId = Random.nextInt(1000, 9999)

        tvOrderId.text = "Order ID: #FK$randomId"

        // CLEAR CART
        CartManager.cartItems.clear()

        btnHome.setOnClickListener {

            val intent = Intent(
                this,
                DashboardActivity::class.java
            )

            intent.flags =
                Intent.FLAG_ACTIVITY_NEW_TASK or
                        Intent.FLAG_ACTIVITY_CLEAR_TASK

            startActivity(intent)
        }
    }
}