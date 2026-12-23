package br.dev.hygino.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import br.dev.hygino.entity.BookEntity
import br.dev.hygino.repository.BookRepository

class FavoriteViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: BookRepository =
        BookRepository.getInstance(application.applicationContext)

    val bookList: LiveData<List<BookEntity>> = repository.getFavoriteBooks().asLiveData()

    fun favorite(id: Int) {
        repository.toggleFavoriteStatus(id)
    }
}