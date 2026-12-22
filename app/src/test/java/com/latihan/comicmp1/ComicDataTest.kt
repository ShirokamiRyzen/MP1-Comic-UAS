package com.latihan.comicmp1

import com.latihan.comicmp1.data.AboutData
import com.latihan.comicmp1.data.ComicData
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ComicDataTest {

    @Test
    fun comicList_hasAtLeastTenUniqueItems() {
        val comics = ComicData.comics
        assertTrue("Minimal 10 item komik harus tersedia", comics.size >= 10)

        val uniqueIds = comics.map { it.id }.toSet()
        val uniqueSlugs = comics.map { it.slug }.toSet()
        val uniqueTitles = comics.map { it.title }.toSet()
        assertEquals("ID komik harus unik", comics.size, uniqueIds.size)
        assertEquals("Slug komik harus unik", comics.size, uniqueSlugs.size)
        assertEquals("Judul komik harus unik", comics.size, uniqueTitles.size)
    }

    @Test
    fun comicItems_haveValidFields() {
        ComicData.comics.forEach { comic ->
            assertTrue(comic.slug.isNotBlank())
            assertTrue(comic.title.isNotBlank())
            assertTrue(comic.indonesianTitle.isNotBlank())
            assertTrue(comic.category.isNotBlank())
            assertTrue(comic.genre.isNotBlank())
            assertTrue(comic.status.isNotBlank())
            assertTrue(comic.author.isNotBlank())
            assertTrue(comic.totalChapters.isNotBlank())
            assertTrue(comic.ageRating.isNotBlank())
            assertTrue(comic.shortDescription.isNotBlank())
            assertTrue(comic.synopsis.length > comic.shortDescription.length)
            assertTrue(comic.coverResId != 0)
        }
    }

    @Test
    fun getComicById_returnsExpectedComicOrNull() {
        val first = ComicData.getComicById(1)
        assertNotNull(first)
        assertEquals("Ao Ashi", first?.title)

        assertNull(ComicData.getComicById(-999))
    }

    @Test
    fun aboutMembers_containsExpectedTeamMembers() {
        val members = AboutData.members
        assertEquals(2, members.size)
        assertTrue(members.any { it.name == "Fatih Firdaus" && it.nim == "241351132" })
        assertTrue(members.any { it.name == "Fadjar Buwana" && it.nim == "241351130" })
        members.forEach { member ->
            assertTrue(member.role.isNotBlank())
            assertTrue(member.photoResId != 0)
        }
    }
}
