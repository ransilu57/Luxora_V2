package com.example.luxora_v2

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.AppCompatImageButton
import androidx.fragment.app.Fragment

class ProfileFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_profile, container, false)

        val detailsButton = view.findViewById<AppCompatImageButton>(R.id.profile_details_btn)

        detailsButton.setOnClickListener {
            // Use activity context if fragment is attached
            activity?.let { context ->
                val intent = Intent(context, ProfileDetailsActivity::class.java)
                startActivity(intent)
            }
        }

        return view
    }
}