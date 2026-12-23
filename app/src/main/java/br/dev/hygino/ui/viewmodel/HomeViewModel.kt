package br.dev.hygino.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import br.dev.hygino.entity.BookEntity
import br.dev.hygino.repository.BookRepository

class HomeViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: BookRepository =
        BookRepository.getInstance(application.applicationContext)

    val bookList: LiveData<List<BookEntity>> = repository.getAllBooks().asLiveData()

    fun favorite(id: Int) {
        repository.toggleFavoriteStatus(id)
    }
}