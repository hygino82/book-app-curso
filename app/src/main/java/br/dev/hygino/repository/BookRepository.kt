package br.dev.hygino.repository

import android.content.Context
import br.dev.hygino.entity.BookEntity
import kotlinx.coroutines.flow.Flow

class BookRepository private constructor(context: Context) {
    private var database = BookDatabase.getDatabase(context).bookDAO()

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

    /*init {
      database.readableDatabase
    }*/


    /**
     * Retorna todos os livros armazenados.
     */
    fun getAllBooks(): Flow<List<BookEntity>> {
        return database.getAllBooks()
    }

    /**
     * Retorna todos os livros marcados como favoritos.
     */
    fun getFavoriteBooks(): Flow<List<BookEntity>> {
        return database.getFavoriteBooks()
    }

    /**
     * Busca um livro pelo ID.
     */
    suspend fun getBookById(id: Int): BookEntity {
        return database.getBookById(id)
    }

    /**
     * Alterna entre true e false o atributo 'favorite'
     * */
    suspend fun toggleFavoriteStatus(id: Int) {
        val book = getBookById(id)
        book.favorite = !book.favorite
        database.update(book)
    }

    /**
     * Remove um livro pelo ID.
     */
    suspend fun deleteBook(id: Int): Boolean {
        return database.delete(getBookById(id)) > 0
    }
}