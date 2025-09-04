package com.example.emailuser

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.emailuser.data.User
import com.example.emailuser.databinding.ActivityMainBinding
import com.example.emailuser.ui.UserAdapter
import com.example.emailuser.ui.UserViewModel
import com.example.emailuser.utils.Resource

class MainActivity : AppCompatActivity() {

    private val userViewModel: UserViewModel by viewModels()
    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: UserAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = UserAdapter(emptyList())
        binding.rvUsers.layoutManager = LinearLayoutManager(this)
        binding.rvUsers.adapter = adapter

        observeData()
        userViewModel.fetchUsers()
    }

    private fun observeData() {
        userViewModel.users.observe(this) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    binding.progressBar.visibility = android.view.View.VISIBLE
                    binding.tvError.visibility = android.view.View.GONE
                }
                is Resource.Success<*> -> {
                    binding.progressBar.visibility = android.view.View.GONE
                    adapter.setData(resource.data as List<User>)
                }
                is Resource.Error -> {
                    binding.progressBar.visibility = android.view.View.GONE
                    binding.tvError.visibility = android.view.View.VISIBLE
                    binding.tvError.text = resource.message
                }
            }
        }
    }
}