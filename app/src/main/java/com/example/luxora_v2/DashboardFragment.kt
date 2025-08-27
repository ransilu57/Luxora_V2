package com.example.luxora_v2

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.AppCompatImageButton
import androidx.fragment.app.Fragment

class DashboardFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_dashboard, container, false)

        val myRoomsButton = view.findViewById<AppCompatImageButton>(R.id.my_rooms_button)

        myRoomsButton.setOnClickListener {
            // Use activity context if fragment is attached
            activity?.let { context ->
                val intent = Intent(context, MyRoomsActivity::class.java)
                startActivity(intent)
            }
        }

        return view
    }
}