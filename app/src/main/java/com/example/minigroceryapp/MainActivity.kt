package com.example.minigroceryapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    lateinit var etPhone: EditText
    lateinit var btnLogin: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etPhone = findViewById(R.id.etPhone)
        btnLogin = findViewById(R.id.btnLogin)

        btnLogin.setOnClickListener {

            val phone = etPhone.text.toString()

            if(phone.length == 10){

                val intent =
                    Intent(this, OtpActivity::class.java)

                startActivity(intent)

            } else {

                Toast.makeText(
                    this,
                    "Enter valid number",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}