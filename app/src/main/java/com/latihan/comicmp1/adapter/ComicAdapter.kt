package com.latihan.comicmp1.adapter

import android.content.res.ColorStateList
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.latihan.comicmp1.R
import com.latihan.comicmp1.databinding.ItemComicBinding
import com.latihan.comicmp1.model.Comic

/**
 * Adapter RecyclerView untuk menampilkan daftar komik dalam Material 3 CardView.
 */
class ComicAdapter(
    private val comics: List<Comic>,
    private val onItemClick: (Comic) -> Unit
) : RecyclerView.Adapter<ComicAdapter.ComicViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ComicViewHolder {
        val binding = ItemComicBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ComicViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ComicViewHolder, position: Int) {
        holder.bind(comics[position])
    }

    override fun getItemCount(): Int = comics.size

    inner class ComicViewHolder(
        private val binding: ItemComicBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(comic: Comic) {
            val context = binding.root.context
            binding.ivComicCover.setImageResource(comic.coverResId)
            binding.ivComicCover.contentDescription =
                context.getString(R.string.cd_comic_cover, comic.title)
            binding.tvComicTitle.text = comic.title
            binding.tvComicCategory.text = comic.category
            binding.tvComicGenre.text = comic.genre
            binding.tvComicChapters.text = comic.totalChapters
            binding.tvComicShortDesc.text = comic.shortDescription

            val isOngoing = comic.status.equals("Ongoing", ignoreCase = true)
            val statusBgColor = ContextCompat.getColor(
                context,
                if (isOngoing) R.color.status_ongoing_bg else R.color.status_tamat_bg
            )
            val statusTextColor = ContextCompat.getColor(
                context,
                if (isOngoing) R.color.status_ongoing_text else R.color.status_tamat_text
            )
            binding.tvComicStatus.text = comic.status
            binding.tvComicStatus.backgroundTintList = ColorStateList.valueOf(statusBgColor)
            binding.tvComicStatus.setTextColor(statusTextColor)

            binding.root.setOnClickListener {
                onItemClick(comic)
            }
        }
    }
}
