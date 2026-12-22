package com.latihan.comicmp1

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.latihan.comicmp1.databinding.ActivitySplashBinding

/**
 * Splash screen kustom yang tampil saat aplikasi pertama kali dibuka
 * sebelum berpindah ke MainActivity.
 */
@SuppressLint("CustomSplashScreen")
class SplashActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashBinding
    private val handler = Handler(Looper.getMainLooper())
    private val navigateRunnable = Runnable {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.splashRoot) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            val pad = resources.getDimensionPixelSize(R.dimen.splash_padding_default)
            view.setPadding(
                systemBars.left + pad,
                systemBars.top + pad,
                systemBars.right + pad,
                systemBars.bottom + pad
            )
            insets
        }

        // Animasi masuk ringan untuk logo dan judul
        binding.llSplashCenter.apply {
            alpha = 0f
            scaleX = 0.9f
            scaleY = 0.9f
            animate()
                .alpha(1f)
                .scaleX(1f)
                .scaleY(1f)
                .setDuration(600L)
                .start()
        }

        handler.postDelayed(navigateRunnable, SPLASH_DELAY_MS)
    }

    override fun onDestroy() {
        super.onDestroy()
        handler.removeCallbacks(navigateRunnable)
    }

    companion object {
        private const val SPLASH_DELAY_MS = 1800L
    }
}
