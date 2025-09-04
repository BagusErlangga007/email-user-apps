package com.example.emailuser.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.emailuser.utils.Resource
import com.example.emailuser.data.RetrofitInstance
import com.example.emailuser.data.User
import kotlinx.coroutines.launch

class UserViewModel : ViewModel() {
    private val _users = MutableLiveData<Resource<List<User>>>()
    val users: LiveData<Resource<List<User>>> = _users

    fun fetchUsers() {
        viewModelScope.launch {
            _users.value = Resource.Loading
            try {
                val response = RetrofitInstance.api.getUsers()
                _users.value = Resource.Success(response)
            } catch (e: Exception) {
                _users.value = Resource.Error(e.message ?: "Unknown Error")
            }
        }
    }
}