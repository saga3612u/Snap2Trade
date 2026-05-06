package com.example.snap2trade

import android.app.DatePickerDialog
import android.os.Bundle
import android.util.Patterns
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.Button
import android.widget.ImageButton
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout
import java.util.*

class SignUpFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_sign_up, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnBack = view.findViewById<ImageButton>(R.id.btnBack)
        val actExperience = view.findViewById<AutoCompleteTextView>(R.id.actExperience)
        val tilFirstName = view.findViewById<TextInputLayout>(R.id.tilFirstName)
        val etFirstName = view.findViewById<TextInputEditText>(R.id.etFirstName)
        val tilLastName = view.findViewById<TextInputLayout>(R.id.tilLastName)
        val etLastName = view.findViewById<TextInputEditText>(R.id.etLastName)
        val tilEmail = view.findViewById<TextInputLayout>(R.id.tilEmail)
        val etEmail = view.findViewById<TextInputEditText>(R.id.etEmail)
        val tilPhone = view.findViewById<TextInputLayout>(R.id.tilPhone)
        val etPhone = view.findViewById<TextInputEditText>(R.id.etPhone)
        val tilPassword = view.findViewById<TextInputLayout>(R.id.tilPassword)
        val etPassword = view.findViewById<TextInputEditText>(R.id.etPassword)
        val tilDOB = view.findViewById<TextInputLayout>(R.id.tilDOB)
        val etDOB = view.findViewById<TextInputEditText>(R.id.etDOB)
        val btnSignUp = view.findViewById<Button>(R.id.btnSignUp)

        // Setup Experience Dropdown
        val items = listOf("Beginner", "Intermediate", "Expert")
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_dropdown_item_1line, items)
        actExperience.setAdapter(adapter)

        // Setup Date Picker
        etDOB.setOnClickListener {
            showDatePickerDialog(etDOB)
        }

        btnBack.setOnClickListener {
            findNavController().navigateUp()
        }

        btnSignUp.setOnClickListener {
            if (validateInputs(
                    tilFirstName, etFirstName,
                    tilLastName, etLastName,
                    tilEmail, etEmail,
                    tilPhone, etPhone,
                    tilPassword, etPassword,
                    tilDOB, etDOB
                )) {
                // Navigate to dashboard or success screen
                findNavController().navigate(R.id.navigation_home)
            }
        }
    }

    private fun showDatePickerDialog(etDOB: TextInputEditText) {
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        val datePickerDialog = DatePickerDialog(
            requireContext(),
            { _, selectedYear, selectedMonth, selectedDay ->
                val date = "$selectedDay/${selectedMonth + 1}/$selectedYear"
                etDOB.setText(date)
            },
            year, month, day
        )
        datePickerDialog.show()
    }

    private fun validateInputs(
        tilFirstName: TextInputLayout, etFirstName: TextInputEditText,
        tilLastName: TextInputLayout, etLastName: TextInputEditText,
        tilEmail: TextInputLayout, etEmail: TextInputEditText,
        tilPhone: TextInputLayout, etPhone: TextInputEditText,
        tilPassword: TextInputLayout, etPassword: TextInputEditText,
        tilDOB: TextInputLayout, etDOB: TextInputEditText
    ): Boolean {
        var isValid = true

        if (etFirstName.text.toString().trim().isEmpty()) {
            tilFirstName.error = "First name required"
            isValid = false
        } else tilFirstName.error = null

        if (etLastName.text.toString().trim().isEmpty()) {
            tilLastName.error = "Last name required"
            isValid = false
        } else tilLastName.error = null

        val email = etEmail.text.toString().trim()
        if (email.isEmpty()) {
            tilEmail.error = "Email required"
            isValid = false
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            tilEmail.error = "Invalid email"
            isValid = false
        } else tilEmail.error = null

        if (etPhone.text.toString().trim().isEmpty()) {
            tilPhone.error = "Phone number required"
            isValid = false
        } else tilPhone.error = null

        if (etPassword.text.toString().trim().isEmpty()) {
            tilPassword.error = "Password required"
            isValid = false
        } else if (etPassword.text.toString().length < 6) {
            tilPassword.error = "Min 6 characters"
            isValid = false
        } else tilPassword.error = null

        if (etDOB.text.toString().trim().isEmpty()) {
            tilDOB.error = "Date of birth required"
            isValid = false
        } else tilDOB.error = null

        return isValid
    }
}
