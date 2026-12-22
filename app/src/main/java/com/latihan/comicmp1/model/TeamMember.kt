package com.latihan.comicmp1.model

import androidx.annotation.DrawableRes

/**
 * Representasi data anggota kelompok pengembang pada halaman About.
 */
data class TeamMember(
    val name: String,
    val nim: String,
    val role: String,
    @param:DrawableRes val photoResId: Int
)
