package com.example.rovo_android

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.rovo_android.databinding.LoginScreenBinding
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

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
        loadCredentials()
        binding.loginButton.setOnClickListener { validateAndLogin() }
        binding.textView.setOnClickListener {
            Toast.makeText(context, "Forgot Password Clicked", Toast.LENGTH_SHORT).show()
        }
    }

    private fun validateAndLogin() {
        val phone = binding.editTextPhone.text?.toString()?.trim().orEmpty()
        val password = binding.editTextNumberPassword.text?.toString().orEmpty()

        /// Clear previous errors
        binding.phoneInputLayout.error = null
        binding.passwordInputLayout.error = null

        var hasError = false

        if (phone.isEmpty()) {
            binding.phoneInputLayout.error = getString(R.string.error_phone_empty)
            hasError = true
        } else if (!isValidPhone(phone)) {
            binding.phoneInputLayout.error = getString(R.string.error_phone_invalid)
            hasError = true
        }

        if (password.isEmpty()) {
            binding.passwordInputLayout.error = getString(R.string.error_password_empty)
            hasError = true
        } else if (password.length < 4) {
            binding.passwordInputLayout.error = getString(R.string.error_password_short)
            hasError = true
        }

        if (!hasError) {
            lifecycleScope.launch {
                val success = dummyApiCall(phone, password)
                if (success) {
                    saveCredentials(phone, password)
                    Snackbar.make(binding.root, "Login Successful", Snackbar.LENGTH_LONG).show()
                    findNavController().navigate(R.id.action_LoginFragment_to_FirstFragment)
                }
            }
        }
    }

    private suspend fun dummyApiCall(phone: String, password: String): Boolean {
        delay(1000)
        return true
    }


    private fun isValidPhone(phone: String): Boolean {
        val digitsOnly = phone.filter { it.isDigit() }
        return digitsOnly.length >=9
    }

    private fun saveCredentials(phone: String, password: String) {
        val sharedPref = activity?.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE) ?: return
        with(sharedPref.edit()) {
            putString(KEY_PHONE, phone)
            putString(KEY_PASSWORD, password)
            apply()
        }
    }

    private fun loadCredentials() {
        val sharedPref = activity?.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE) ?: return
        val phone = sharedPref.getString(KEY_PHONE, null)
        val password = sharedPref.getString(KEY_PASSWORD, null)

        binding.editTextPhone.setText(phone)
        binding.editTextNumberPassword.setText(password)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        private const val PREF_NAME = "login_prefs"
        private const val KEY_PHONE = "phone"
        private const val KEY_PASSWORD = "password"
    }
}
