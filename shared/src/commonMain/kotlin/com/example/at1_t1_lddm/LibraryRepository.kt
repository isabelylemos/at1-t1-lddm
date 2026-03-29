package com.example.at1_t1_lddm

interface LibraryRepository {
    suspend fun getAuthors(): List<Author>
    suspend fun addAuthor(name: String): Int
    suspend fun updateAuthor(id: Int, name: String): Boolean
    suspend fun deleteAuthor(id: Int): Boolean

    suspend fun getBooks(): List<Book>
    suspend fun addBook(title: String, authorId: Int): Int
    suspend fun updateBook(id: Int, title: String): Boolean
    suspend fun deleteBook(id: Int): Boolean
}