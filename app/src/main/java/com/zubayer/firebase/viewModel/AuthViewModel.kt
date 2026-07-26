package com.zubayer.firebase.viewModel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.zubayer.firebase.repository.AuthRepository
import kotlinx.coroutines.launch

class AuthViewModel : ViewModel(

) {

    private val repository = AuthRepository()

    val loading = MutableLiveData<Boolean>(false)
    val success = MutableLiveData<Boolean>(false)
    val error = MutableLiveData<String>()

    fun signUp(email: String, password: String) {
        viewModelScope.launch {
            loading.value = true
            val result = repository.signUp(email, password)
            loading.value = false

            if (result.isSuccess) {
                success.value = true
            } else {
                error.value = result.exceptionOrNull()?.message
            }
        }
    }

    fun signIn(email: String, password: String) {
        viewModelScope.launch {

            loading.value = true
            val result = repository.signIn(email, password)
            loading.value = false

            if (result.isSuccess) {
                success.value = true
            } else {
                error.value = result.exceptionOrNull()?.message
            }

        }
    }

    fun logOut() {
        repository.logOut()
    }

    fun isLoggedIn(): Boolean {
        return repository.getCurrentUser() != null
    }

    fun getUserEmail(): String? {
        return (repository.getCurrentUser()?: "").toString()
    }


}