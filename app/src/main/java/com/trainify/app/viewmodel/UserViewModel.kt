package com.trainify.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.trainify.app.data.models.User
import com.trainify.app.data.repository.FirebaseRepo
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserViewModel @Inject constructor(
    private val repo: FirebaseRepo
) : ViewModel() {

    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser: StateFlow<User?> = _currentUser

    init {
        loadUserData()
    }

    private fun loadUserData() {
        val uid = repo.getCurrentUser()?.uid
        if (uid != null) {
            viewModelScope.launch {
                _currentUser.value = repo.getUserDetails(uid)
            }
        }
    }
}
