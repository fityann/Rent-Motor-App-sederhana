package com.fityan.sewamotors

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.text.NumberFormat
import java.util.Locale

class ResultActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        // Inisialisasi View
        val tvNoSewa = findViewById<TextView>(R.id.tvResNoSewa)
        val tvNama = findViewById<TextView>(R.id.tvResNama)
        val tvPaket = findViewById<TextView>(R.id.tvResPaket)
        val tvDurasi = findViewById<TextView>(R.id.tvResDurasi)
        val tvMerk = findViewById<TextView>(R.id.tvResMerk)
        val tvTotal = findViewById<TextView>(R.id.tvResTotal)
        val btnKembali = findViewById<Button>(R.id.btnKembali)
        val btnHistory = findViewById<Button>(R.id.btnLihatHistory)
        btnHistory.setOnClickListener {
            val intent = Intent(this, HistoryActivity::class.java)
            startActivity(intent)
        }

        // Tangkap data dari Intent
        val noSewa = intent.getStringExtra("NO_SEWA")
        val nama = intent.getStringExtra("NAMA")
        val paket = intent.getStringExtra("PAKET")
        val durasi = intent.getIntExtra("DURASI", 0)
        val merk = intent.getStringExtra("MERK")
        val total = intent.getIntExtra("TOTAL", 0)

        // Format Rupiah
        val localeID = Locale("in", "ID")
        val formatRupiah = NumberFormat.getCurrencyInstance(localeID)

        // Tampilkan data
        tvNoSewa.text = "Nomor Sewa: $noSewa"
        tvNama.text = "Nama Penyewa: $nama"
        tvPaket.text = "Paket Sewa: $paket"
        tvDurasi.text = "Lama Sewa: $durasi ($paket)"
        tvMerk.text = "Merek Motor: $merk"
        tvTotal.text = "TOTAL BAYAR: ${formatRupiah.format(total)}"

        // Tombol kembali ke menu utama
        btnKembali.setOnClickListener {
            finish() // Menutup halaman ini dan kembali ke MainActivity
        }
    }
}