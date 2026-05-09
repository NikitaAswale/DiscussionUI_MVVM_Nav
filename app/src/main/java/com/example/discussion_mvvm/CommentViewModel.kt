package com.example.discussion_mvvm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CommentViewModel : ViewModel(){
    private val repository = Repository()

    private val _posts = MutableStateFlow<List<Post>>(emptyList())
    val posts: StateFlow<List<Post>> = _posts

    private val _comments = MutableStateFlow<List<Comment>>(emptyList())
    val comments: StateFlow<List<Comment>> = _comments

    init {
        fetchData()
    }

    fun fetchData() {
        viewModelScope.launch {
            _posts.value = repository.getData()
        }
    }

    fun fetchComments(postId: Int) {
        viewModelScope.launch {
            _comments.value = repository.getComments(postId)
        }
    }
}