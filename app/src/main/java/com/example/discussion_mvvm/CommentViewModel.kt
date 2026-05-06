package com.example.discussion_mvvm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CommentViewModel : ViewModel(){
    private val repository = Repository()

    private val _data = MutableStateFlow<List<data>>(emptyList())
    val data: StateFlow<List<data>> = _data

    private val _comments = MutableStateFlow<List<data>>(emptyList())
    val comments: StateFlow<List<data>> = _comments

    init {
        fetchData()
        fetchComments()
    }

    fun fetchData() {
        viewModelScope.launch {
            _data.value = repository.getData()
        }
    }

    fun fetchComments() {
        viewModelScope.launch {
            _comments.value = repository.getComments()
        }
    }
}