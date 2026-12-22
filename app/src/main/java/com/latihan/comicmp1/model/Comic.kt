package com.latihan.comicmp1.model

import androidx.annotation.DrawableRes

/**
 * Representasi data satu judul komik dari katalog Komiku.
 */
data class Comic(
    val id: Int,
    val slug: String,
    val title: String,
    val indonesianTitle: String,
    val category: String,
    val genre: String,
    val status: String,
    val author: String,
    val totalChapters: String,
    val ageRating: String,
    val shortDescription: String,
    val synopsis: String,
    @param:DrawableRes val coverResId: Int
)
