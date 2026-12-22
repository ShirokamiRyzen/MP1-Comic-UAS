package com.latihan.comicmp1

import android.content.Intent
import android.content.res.ColorStateList
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.latihan.comicmp1.data.ComicData
import com.latihan.comicmp1.databinding.ActivityDetailBinding
import com.latihan.comicmp1.model.Comic

/**
 * Halaman detail yang menampilkan informasi lengkap komik di dalam ScrollView
 * serta tombol bagikan (action_share).
 */
class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.detailRoot) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(systemBars.left, 0, systemBars.right, systemBars.bottom)
            insets
        }

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.setNavigationOnClickListener { finish() }

        val comicId = intent.getIntExtra(EXTRA_COMIC_ID, -1)
        val comic = ComicData.getComicById(comicId)
        if (comic == null) {
            finish()
            return
        }

        bindComicDetail(comic)
    }

    private fun bindComicDetail(comic: Comic) {
        supportActionBar?.title = comic.title

        binding.ivDetailCover.setImageResource(comic.coverResId)
        binding.ivDetailCover.contentDescription = getString(R.string.cd_comic_cover, comic.title)
        binding.tvDetailTitle.text = comic.title

        if (comic.indonesianTitle.isNotBlank() &&
            !comic.indonesianTitle.equals(comic.title, ignoreCase = true)
        ) {
            binding.tvDetailIndoTitle.visibility = View.VISIBLE
            binding.tvDetailIndoTitle.text = comic.indonesianTitle
        } else {
            binding.tvDetailIndoTitle.visibility = View.GONE
        }

        binding.tvDetailCategory.text = comic.category
        binding.tvDetailChaptersBadge.text = comic.totalChapters

        val isOngoing = comic.status.equals("Ongoing", ignoreCase = true)
        val statusBgColor = ContextCompat.getColor(
            this,
            if (isOngoing) R.color.status_ongoing_bg else R.color.status_tamat_bg
        )
        val statusTextColor = ContextCompat.getColor(
            this,
            if (isOngoing) R.color.status_ongoing_text else R.color.status_tamat_text
        )
        binding.tvDetailStatus.text = comic.status
        binding.tvDetailStatus.backgroundTintList = ColorStateList.valueOf(statusBgColor)
        binding.tvDetailStatus.setTextColor(statusTextColor)

        binding.tvDetailAuthor.text = comic.author
        binding.tvDetailGenre.text = comic.genre
        binding.tvDetailChapters.text = comic.totalChapters
        binding.tvDetailAgeRating.text = comic.ageRating
        binding.tvDetailSynopsis.text = comic.synopsis

        binding.actionShare.setOnClickListener {
            shareComic(comic)
        }
    }

    private fun shareComic(comic: Comic) {
        val shareText = getString(
            R.string.share_message_format,
            comic.title,
            comic.category,
            comic.author,
            comic.genre,
            comic.status,
            comic.totalChapters,
            comic.shortDescription
        )
        val sendIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, comic.title)
            putExtra(Intent.EXTRA_TEXT, shareText)
        }
        startActivity(Intent.createChooser(sendIntent, getString(R.string.share_chooser_title)))
    }

    companion object {
        const val EXTRA_COMIC_ID = "extra_comic_id"
    }
}
