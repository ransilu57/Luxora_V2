package com.example.luxora_v2

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.util.Log
import android.widget.Button
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatImageButton
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Onboard1Activity : AppCompatActivity() {

    lateinit var Next_Btn :AppCompatImageButton
    lateinit var Skip_Btn :Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge() // Optional, for immersive UI
        setContentView(R.layout.activity_onboard1)

        Next_Btn = findViewById(R.id.onboard1_next)
        Skip_Btn = findViewById(R.id.skip1)

        Next_Btn.setOnClickListener {
            val intent = Intent(this, Onboard2Activity::class.java)
            startActivity(intent)
        }

        Skip_Btn.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }

    }
}
