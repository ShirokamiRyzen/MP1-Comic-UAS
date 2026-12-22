package com.latihan.comicmp1

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.latihan.comicmp1.data.AboutData
import com.latihan.comicmp1.databinding.ActivityAboutBinding
import com.latihan.comicmp1.databinding.ItemMemberBinding

/**
 * Halaman About yang menampilkan informasi aplikasi serta foto, nama, dan NIM anggota kelompok.
 */
class AboutActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAboutBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityAboutBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.aboutRoot) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(systemBars.left, 0, systemBars.right, systemBars.bottom)
            insets
        }

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.setNavigationOnClickListener { finish() }

        populateMembers()
    }

    private fun populateMembers() {
        binding.llMembers.removeAllViews()
        AboutData.members.forEach { member ->
            val memberBinding = ItemMemberBinding.inflate(
                layoutInflater,
                binding.llMembers,
                false
            )
            memberBinding.ivMemberPhoto.setImageResource(member.photoResId)
            memberBinding.ivMemberPhoto.contentDescription =
                getString(R.string.cd_member_photo, member.name)
            memberBinding.tvMemberName.text = member.name
            memberBinding.tvMemberNim.text = "NIM: ${member.nim}"
            memberBinding.tvMemberRole.text = member.role
            binding.llMembers.addView(memberBinding.root)
        }
    }
}
