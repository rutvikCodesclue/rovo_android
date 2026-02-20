package com.example.rovo_android.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.rovo_android.data.model.User
import com.example.rovo_android.databinding.ItemUserBinding

class UserAdapter(private val users: List<User>) : RecyclerView.Adapter<UserAdapter.UserViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        val binding = ItemUserBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return UserViewHolder(binding)
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        holder.bind(users[position])
    }

    override fun getItemCount() = users.size

    inner class UserViewHolder(private val binding: ItemUserBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(user: User) {
            binding.userId.text = "ID: ${user.id}"
            binding.userName.text =user.name
            binding.userUsername.text = "(@${user.username})"
            binding.userEmail.text = "Email: "+user.email
            binding.userPhone.text = "Phone: "+user.phone
            binding.userWebsite.text ="Website: ${user.website})"
            val address = "${user.address.street}, ${user.address.suite}, ${user.address.city}, ${user.address.zipcode}"
            binding.userAddress.text = "Address: "+address
            val company = "${user.company.name}\n${user.company.catchPhrase}\n${user.company.bs}"
            binding.userCompany.text = "Company: "+company
        }
    }
}