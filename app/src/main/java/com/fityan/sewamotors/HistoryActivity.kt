package com.fityan.sewamotors

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class HistoryActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_history)

        val tvList = findViewById<TextView>(R.id.tvListHistory)
        val btnBack = findViewById<Button>(R.id.btnBackMain)

        // Ambil data dari object DataHistory
        val listData = DataHistory.listHistory

        if (listData.isEmpty()) {
            tvList.text = "Belum ada transaksi penyewaan."
        } else {
            val displayData = StringBuilder()
            // Loop untuk menampilkan semua data yang tersimpan
            for (item in listData) {
                displayData.append("ID: ${item.noSewa}\n")
                displayData.append("Nama: ${item.nama}\n")
                displayData.append("Motor: ${item.merk} (${item.jenis})\n")
                displayData.append("Total: Rp ${item.total}\n")
                displayData.append("----------------------------\n\n")
            }
            tvList.text = displayData.toString()
        }

        btnBack.setOnClickListener {
            finish() // Kembali ke halaman sebelumnya
        }
    }
}