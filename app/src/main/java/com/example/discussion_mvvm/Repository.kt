package com.example.discussion_mvvm

import org.w3c.dom.Comment
import retrofit2.Retrofit

class Repository {

    private val apiService = RetrofitInstance.api

    suspend fun getComments(): List<comments>{
        return try {
            apiService.getComments()
        }catch (e: Exception) {
            emptyList()
        }
    }
}