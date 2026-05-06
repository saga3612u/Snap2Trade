package com.example.snap2trade

import android.os.Bundle
import android.util.Patterns
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageButton
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class ForgotPasswordFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_forgot_password, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnBack = view.findViewById<ImageButton>(R.id.btnBack)
        val tilEmail = view.findViewById<TextInputLayout>(R.id.tilEmail)
        val etEmail = view.findViewById<TextInputEditText>(R.id.etEmail)
        val btnSendLink = view.findViewById<Button>(R.id.btnSendLink)

        btnBack?.setOnClickListener {
            findNavController().navigateUp()
        }

        btnSendLink?.setOnClickListener {
            val email = etEmail?.text.toString().trim()
            if (email.isEmpty()) {
                tilEmail?.error = "Email is required"
            } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                tilEmail?.error = "Invalid email format"
            } else {
                tilEmail?.error = null
                // Mocking success
                Toast.makeText(requireContext(), "Reset link sent to $email", Toast.LENGTH_SHORT).show()
                findNavController().navigateUp()
            }
        }
    }
}
