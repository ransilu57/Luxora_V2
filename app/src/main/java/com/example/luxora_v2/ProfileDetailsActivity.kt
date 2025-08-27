package com.example.luxora_v2

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ProfileDetailsActivity : AppCompatActivity() {

    lateinit var Back_Btn : ImageButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge() // Optional, for immersive UI
        setContentView(R.layout.activity_profiledetails)

        Back_Btn = findViewById(R.id.btn_back)

        Back_Btn.setOnClickListener {
            onBackPressedDispatcher.onBackPressed() // This ensures correct back navigation
        }


    }
}
