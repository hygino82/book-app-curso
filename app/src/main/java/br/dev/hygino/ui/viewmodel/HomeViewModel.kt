package br.dev.hygino.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import br.dev.hygino.entity.BookEntity
import br.dev.hygino.repository.BookRepository

class HomeViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: BookRepository =
        BookRepository.getInstance(application.applicationContext)
    private val _bookList = MutableLiveData<List<BookEntity>>()

    val books: LiveData<List<BookEntity>> = _bookList


    init {
        if (repository.getAllBooks().isEmpty()) {
            repository.loadInitialData()
        }
    }

    fun getAllBooks() {
        _bookList.value = repository.getAllBooks()
    }

    fun favorite(id: Int) {
        repository.toggleFavoriteStatus(id)
    }
}