package com.example.discussion_mvvm

class Repository {

    private val apiService = RetrofitInstance.api

    suspend fun getData(): List<data>{
        return try {
            apiService.getData()
        }catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun getComments(): List<data>{
        return try {
            apiService.getComments()
        }catch (e: Exception) {
            emptyList()
        }
    }
}