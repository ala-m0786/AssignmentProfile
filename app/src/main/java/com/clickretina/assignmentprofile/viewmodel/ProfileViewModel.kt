package com.clickretina.assignmentprofile.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.clickretina.assignmentprofile.data.model.UserProfile
import com.clickretina.assignmentprofile.data.network.RetrofitClient
import kotlinx.coroutines.launch

class ProfileViewModel : ViewModel() {

    var isLoading by mutableStateOf(true)
        private set

    var profile by mutableStateOf<UserProfile?>(null)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    init {
        fetchProfile()
    }

    private fun fetchProfile() {
        viewModelScope.launch {
            try {
                profile = RetrofitClient.api.getProfile()
            } catch (e: Exception) {
                errorMessage = "Something went wrong. Please try again."
            } finally {
                isLoading = false
            }
        }
    }
}