package com.example.checkmyprofile

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.commit
import android.util.Log

/**
 * Fragment = a piece of UI with its own layout and logic.
 * The Activity hosts it inside the fragment_container (body).
 */
class LoginFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_login, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val emailInput = view.findViewById<EditText>(R.id.email)
        val passwordInput = view.findViewById<EditText>(R.id.password)

        view.findViewById<Button>(R.id.btn_login).setOnClickListener {
            
            val email = emailInput.text.toString().trim()
            val password = passwordInput.text.toString().trim()

            
            Log.d("LoginFragment", "email: $email")
            Log.d("LoginFragment", "password: $password")

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(requireContext(), "Please fill in all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (email != "admin" || password != "admin") {
                Toast.makeText(requireContext(), "Invalid email or password", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Pass data to HomeFragment via Bundle
            val homeFragment = HomeFragment().apply {
                arguments = Bundle().apply {
                    putString("email", email)
                    putString("password", password)
                }
            }

            parentFragmentManager.commit {
                replace(R.id.fragment_container, homeFragment)
                addToBackStack(null) 
            }
        }
    }
}
