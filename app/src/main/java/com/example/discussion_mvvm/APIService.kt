package com.example.discussion_mvvm

import retrofit2.http.GET
import retrofit2.http.Path

interface APIService {

    @GET("posts")
    suspend fun getData(): List<Post>

    @GET("posts/{id}/comments")
    suspend fun getComments(
        @Path("id" ) postId: Int
    ): List<Comment>
}