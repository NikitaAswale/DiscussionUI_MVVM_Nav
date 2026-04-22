package com.example.discussion_mvvm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import org.w3c.dom.Comment

class CommentViewModel : ViewModel(){
    private val repository = Repository()

    private val _comment = MutableStateFlow<List<comments>>(emptyList())
    val comments: StateFlow<List<comments>> = _comment

    init {
        fetchComments()
    }

    fun fetchComments() {
        viewModelScope.launch {
            _comment.value = repository.getComments()
        }
    }

}