package com.example.discussion_mvvm

import retrofit2.http.GET

interface APIService {

    @GET("posts")
    suspend fun getData(): List<data>

    @GET("posts/{id}/comments")
    suspend fun getComments(): List<data>
}