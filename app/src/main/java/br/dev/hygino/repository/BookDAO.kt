package br.dev.hygino.repository

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import br.dev.hygino.entity.BookEntity

@Dao
interface BookDAO {

    @Query("SELECT * FROM Book")
    fun getAllBooks(): List<BookEntity>

    @Query("SELECT * FROM Book WHERE  favorite =  1")
    fun getFavoriteBooks(): List<BookEntity>

    @Query("SELECT * FROM Book WHERE  id =  :id")
    fun getBookById(id: Int): BookEntity

    @Update
    fun update(book: BookEntity)

    @Delete
    fun delete(book: BookEntity):Int

    @Insert
    fun insert(books: List<BookEntity>)
}