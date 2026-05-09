package com.example.discussion_mvvm

class Repository {

    private val apiService = RetrofitInstance.api

    suspend fun getData(): List<Post>{
        return try {
            apiService.getData()
        }catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun getComments(postId: Int): List<Comment>{
        return try {
            apiService.getComments(postId)
        }catch (e: Exception) {
            emptyList()
        }
    }
}