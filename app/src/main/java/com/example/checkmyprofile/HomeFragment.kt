package com.example.checkmyprofile

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.commit

/**
 * Second fragment — the "Home" screen.
 * Shown after "Login"; can go back to Login.
 */
class HomeFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        view.findViewById<android.widget.Button>(R.id.btn_back_to_login).setOnClickListener {
            // Pop back stack = go back to previous fragment (Login)
            parentFragmentManager.popBackStack()
        }
    }
}
