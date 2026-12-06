package br.dev.hygino.repository

import android.content.Context
import br.dev.hygino.entity.BookEntity


class BookRepository private constructor(context: Context) {
    private var database = BookDatabaseHelper(context)

    companion object {
        private lateinit var instance: BookRepository

        // Implementação do singleton
        fun getInstance(context: Context): BookRepository {
            synchronized(this) {
                if (!::instance.isInitialized) {
                    instance = BookRepository(context)
                }
            }
            return instance
        }
    }

    private val books = mutableListOf<BookEntity>()

    init {
      database.readableDatabase
    }


    /**
     * Retorna todos os livros armazenados.
     */
    fun getAllBooks(): List<BookEntity> {
        return books
    }

    /**
     * Retorna todos os livros marcados como favoritos.
     */
    fun getFavoriteBooks(): List<BookEntity> {
        return books.filter { it.favorite }
    }

    /**
     * Busca um livro pelo ID.
     */
    fun getBookById(id: Int): BookEntity? {
        return books.find { it.id == id }
    }

    /**
     * Alterna entre true e false o atributo 'favorite'
     * */
    fun toggleFavoriteStatus(id: Int) {
        val book = books.find { it.id == id }
        if (book != null) {
            // Alterna entre true e false
            book.favorite = !book.favorite
        }
    }

    /**
     * Remove um livro pelo ID.
     */
    fun deleteBook(id: Int): Boolean {
        return books.removeIf { it.id == id }
    }
}