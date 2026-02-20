package com.example.rovo_android

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.rovo_android.adapter.UserAdapter
import com.example.rovo_android.databinding.FragmentFirstBinding
import com.example.rovo_android.network.RetrofitClient
import kotlinx.coroutines.launch

/**
 * A simple [Fragment] subclass as the default destination in the navigation.
 */
class FirstFragment : Fragment() {

    private var _binding: FragmentFirstBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentFirstBinding.inflate(inflater, container, false)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.logoutButton.setOnClickListener {
            // Clear SharedPreferences
            val sharedPref = activity?.getSharedPreferences("login_prefs", Context.MODE_PRIVATE) ?: return@setOnClickListener
            with(sharedPref.edit()) {
                clear()
                apply()
            }

            // Navigate to LoginFragment
            findNavController().navigate(R.id.action_FirstFragment_to_LoginFragment)
        }

        lifecycleScope.launch {
            val users = RetrofitClient.instance.getUsers()
            binding.userList.layoutManager = LinearLayoutManager(context)
            binding.userList.adapter = UserAdapter(users)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}