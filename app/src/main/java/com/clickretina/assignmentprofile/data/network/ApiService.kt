package com.clickretina.assignmentprofile.data.network

import com.clickretina.assignmentprofile.data.model.UserProfile
import retrofit2.http.GET

interface ApiService {

    @GET("android-assesment/profile/refs/heads/main/data.json")
    suspend fun getProfile(): UserProfile
}