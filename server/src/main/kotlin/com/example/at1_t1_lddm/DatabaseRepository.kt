package com.example.at1_t1_lddm

import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.transactions.transaction

class DatabaseRepository : LibraryRepository {

    override suspend fun getAuthors(): List<Author> = transaction {
        AuthorsTable.selectAll().map {
            Author(id = it[AuthorsTable.id], name = it[AuthorsTable.name])
        }
    }

    override suspend fun addAuthor(name: String): Int = transaction {
        AuthorsTable.insert { it[AuthorsTable.name] = name }[AuthorsTable.id]
    }

    override suspend fun updateAuthor(id: Int, name: String): Boolean = transaction {
        AuthorsTable.update({ AuthorsTable.id eq id }) {
            it[AuthorsTable.name] = name
        } > 0
    }

    override suspend fun deleteAuthor(id: Int): Boolean = transaction {
        AuthorsTable.deleteWhere { AuthorsTable.id eq id } > 0
    }

    override suspend fun getBooks(): List<Book> = transaction {
        BooksTable.selectAll().map {
            Book(id = it[BooksTable.id], title = it[BooksTable.title], authorId = it[BooksTable.authorId])
        }
    }

    override suspend fun addBook(title: String, authorId: Int): Int = transaction {
        BooksTable.insert {
            it[BooksTable.title] = title
            it[BooksTable.authorId] = authorId
        }[BooksTable.id]
    }

    override suspend fun updateBook(id: Int, title: String): Boolean = transaction {
        BooksTable.update({ BooksTable.id eq id }) {
            it[BooksTable.title] = title
        } > 0
    }

    override suspend fun deleteBook(id: Int): Boolean = transaction {
        BooksTable.deleteWhere { BooksTable.id eq id } > 0
    }
}