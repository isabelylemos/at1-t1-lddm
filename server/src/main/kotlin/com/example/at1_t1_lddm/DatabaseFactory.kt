package com.example.at1_t1_lddm

import com.zaxxer.hikari.HikariConfig
import com.zaxxer.hikari.HikariDataSource
import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.SchemaUtils
import org.jetbrains.exposed.sql.Table
import org.jetbrains.exposed.sql.transactions.transaction
import org.jetbrains.exposed.sql.selectAll
import org.jetbrains.exposed.sql.insert

object AuthorsTable : Table("authors") {
    val id = integer("id").autoIncrement()
    val name = varchar("name", 100)
    override val primaryKey = PrimaryKey(id)
}

object BooksTable : Table("books") {
    val id = integer("id").autoIncrement()
    val title = varchar("title", 255)
    val authorId = integer("author_id").references(AuthorsTable.id)
    override val primaryKey = PrimaryKey(id)
}

object DatabaseFactory {
    fun init() {
        val config = HikariConfig().apply {
            driverClassName = "org.postgresql.Driver"
            jdbcUrl = "jdbc:postgresql://localhost:5432/library_db"
            username = "isabely_user"
            password = "senha_segura"
            maximumPoolSize = 3
            isAutoCommit = false
            transactionIsolation = "TRANSACTION_REPEATABLE_READ"
            validate()
        }
        val dataSource = HikariDataSource(config)
        Database.connect(dataSource)

        transaction {
            SchemaUtils.create(AuthorsTable, BooksTable)

            if (AuthorsTable.selectAll().empty()) {
                val authorId1 = AuthorsTable.insert {
                    it[name] = "Machado de Assis"
                }[AuthorsTable.id]

                BooksTable.insert {
                    it[title] = "Dom Casmurro"
                    it[this.authorId] = authorId1
                }

                val authorId2 = AuthorsTable.insert {
                    it[name] = "Colleen Hover"
                }[AuthorsTable.id]

                BooksTable.insert {
                    it[title] = "Verity"
                    it[this.authorId] = authorId2
                }

                val authorId3 = AuthorsTable.insert {
                    it[name] = "Freida McFadden"
                }[AuthorsTable.id]

                BooksTable.insert {
                    it[title] = "A Empregada"
                    it[this.authorId] = authorId3
                }

                val authorId4 = AuthorsTable.insert {
                    it[name] = "Taylor Jenkins Reid"
                }[AuthorsTable.id]

                BooksTable.insert {
                    it[title] = "Os Sete Maridos de Evelyn Hugo"
                    it[this.authorId] = authorId4
                }
            }
        }
    }
}