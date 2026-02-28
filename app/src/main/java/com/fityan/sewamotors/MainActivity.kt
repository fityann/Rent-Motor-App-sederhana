package com.fityan.sewamotors

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Inisialisasi View
        val etNoSewa = findViewById<EditText>(R.id.etNoSewa)
        val etNama = findViewById<EditText>(R.id.etNamaPenyewa)
        val etAlamat = findViewById<EditText>(R.id.etAlamat)
        val etNoIdentitas = findViewById<EditText>(R.id.etNoIdentitas)

        val spMerk = findViewById<Spinner>(R.id.spMerkMotor)
        val spJenis = findViewById<Spinner>(R.id.spJenisMotor)
        val rgPaket = findViewById<RadioGroup>(R.id.rgPaket)
        val etDurasi = findViewById<EditText>(R.id.etDurasi)
        val btnHitung = findViewById<Button>(R.id.btnHitung)

        // 2. Setup Spinner Merk Motor
        val listMerk = arrayOf("Honda", "Yamaha", "Suzuki", "Kawasaki")
        val adapterMerk = ArrayAdapter(this, android.R.layout.simple_spinner_item, listMerk)
        adapterMerk.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spMerk.adapter = adapterMerk

        // 3. Setup Spinner Jenis Motor (CC)
        val listJenis = arrayOf("100cc", "125cc", "150cc")
        val adapterJenis = ArrayAdapter(this, android.R.layout.simple_spinner_item, listJenis)
        adapterJenis.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spJenis.adapter = adapterJenis

        // 4. Logic Tombol Hitung
        btnHitung.setOnClickListener {
            val durasiStr = etDurasi.text.toString()

            // Validasi Input Durasi
            if (durasiStr.isEmpty()) {
                etDurasi.error = "Durasi tidak boleh kosong"
                return@setOnClickListener
            }

            val durasi = durasiStr.toInt()
            var total = 0
            var namaPaket = ""

            // Logic Perhitungan
            when (rgPaket.checkedRadioButtonId) {
                R.id.rbHarian -> {
                    total = durasi * 50000
                    namaPaket = "Harian"
                }
                R.id.rbMingguan -> {
                    total = durasi * 300000
                    namaPaket = "Mingguan"
                }
                R.id.rbBulanan -> {
                    total = durasi * 1000000
                    namaPaket = "Bulanan"
                }
                else -> {
                    Toast.makeText(this, "Silakan pilih paket sewa!", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }
            }

            // --- BAGIAN BARU: SIMPAN KE HISTORY ---
            val transaksiBaru = Sewa(
                noSewa = etNoSewa.text.toString(),
                nama = etNama.text.toString(),
                alamat = etAlamat.text.toString(),
                noIdentitas = etNoIdentitas.text.toString(),
                merk = spMerk.selectedItem.toString(),
                jenis = spJenis.selectedItem.toString(),
                paket = namaPaket,
                durasi = durasi,
                total = total
            )

            // Masukkan data ke gudang static agar history bertambah
            DataHistory.listHistory.add(transaksiBaru)
            // --------------------------------------

            // 5. Kirim data ke ResultActivity (Halaman Struk)
            val intent = Intent(this, ResultActivity::class.java).apply {
                putExtra("NO_SEWA", transaksiBaru.noSewa)
                putExtra("NAMA", transaksiBaru.nama)
                putExtra("ALAMAT", transaksiBaru.alamat)
                putExtra("NO_IDENTITAS", transaksiBaru.noIdentitas)
                putExtra("MERK", transaksiBaru.merk)
                putExtra("JENIS", transaksiBaru.jenis)
                putExtra("PAKET", transaksiBaru.paket)
                putExtra("DURASI", transaksiBaru.durasi)
                putExtra("TOTAL", transaksiBaru.total)
            }
            startActivity(intent)
        }
    }
}