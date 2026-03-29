package com.example.at1_t1_lddm

import kotlinx.serialization.Serializable

@Serializable
data class Author(
    val id: Int? = null,
    val name: String
)

@Serializable
data class Book(
    val id: Int? = null,
    val title: String,
    val authorId: Int
)