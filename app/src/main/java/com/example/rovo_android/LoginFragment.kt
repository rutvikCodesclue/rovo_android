package com.example.rovo_android

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.rovo_android.databinding.LoginScreenBinding

class LoginFragment : Fragment() {

    private var _binding: LoginScreenBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = LoginScreenBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.loginButton.setOnClickListener { validateAndLogin() }
    }

    private fun validateAndLogin() {
        val phone = binding.editTextPhone.text?.toString()?.trim().orEmpty()
        val password = binding.editTextNumberPassword.text?.toString().orEmpty()

        /// Clear previous errors
        binding.editTextPhone.error = null
        binding.editTextNumberPassword.error = null

        var hasError = false

        if (phone.isEmpty()) {
            binding.editTextPhone.error = getString(R.string.error_phone_empty)
            hasError = true
        } else if (!isValidPhone(phone)) {
            binding.editTextPhone.error = getString(R.string.error_phone_invalid)
            hasError = true
        }

        if (password.isEmpty()) {
            binding.editTextNumberPassword.error = getString(R.string.error_password_empty)
            hasError = true
        } else if (password.length < 6) {
            binding.editTextNumberPassword.error = getString(R.string.error_password_short)
            hasError = true
        }

        if (!hasError) {
            // Validation passed — add your login API call or navigation here
            Toast.makeText(requireContext(), getString(R.string.login), Toast.LENGTH_SHORT).show()
        }
    }

    private fun isValidPhone(phone: String): Boolean {
        val digitsOnly = phone.filter { it.isDigit() }
        return digitsOnly.length == 10
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
