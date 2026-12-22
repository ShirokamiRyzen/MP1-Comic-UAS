package com.latihan.comicmp1.data

import com.latihan.comicmp1.R
import com.latihan.comicmp1.model.TeamMember

/**
 * Data anggota kelompok yang ditampilkan pada halaman About.
 */
object AboutData {
    val members: List<TeamMember> = listOf(
        TeamMember(
            name = "Fatih Firdaus",
            nim = "241351132",
            role = "Teknik Informatika • STT. Wastukancana Purwakarta",
            photoResId = R.drawable.photo_member_placeholder
        ),
        TeamMember(
            name = "Fadjar Buwana",
            nim = "241351130",
            role = "Teknik Informatika • STT. Wastukancana Purwakarta",
            photoResId = R.drawable.photo_member_placeholder
        )
    )
}
