package com.example.luxora_v2

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()  // Enables edge-to-edge support
        setContentView(R.layout.activity_main)

        // Handle edge-to-edge insets for system bars (status and navigation bars)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // If this is the first time the activity is created, load the default fragment (HomeFragment)
        if (savedInstanceState == null) {
            replaceFragment(HomeFragment()) // Default fragment is HomeFragment
        }

        // BottomNavigationView setup for fragment switching
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigationView2)
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.bottom_home -> {
                    replaceFragment(HomeFragment()) // Switch to home fragment
                    true
                }
                R.id.bottom_dashboard -> {
                    replaceFragment(DashboardFragment()) // Switch to dashboard fragment
                    true
                }
                R.id.bottom_settings -> {
                    replaceFragment(SettingsFragment()) // Switch to dashboard fragment
                    true
                }
                R.id.bottom_profile -> {
                    replaceFragment(ProfileFragment()) // Switch to dashboard fragment
                    true
                }

                else -> false
            }
        }
    }

    // Helper method to replace fragments dynamically
    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.frame_container, fragment) // Replace the container with the desired fragment
            .commit()
    }
}
