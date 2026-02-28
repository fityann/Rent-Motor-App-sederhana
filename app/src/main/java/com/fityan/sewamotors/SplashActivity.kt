package com.fityan.sewamotors

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.fityan.sewamotors.R

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        // Sembunyikan Header atas (ActionBar) agar full screen
        supportActionBar?.hide()

        // Delay 3 detik (3000ms)
        Handler(Looper.getMainLooper()).postDelayed({
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish() // Hancurkan activity ini agar tidak bisa balik lagi
        }, 3000)
    }
}