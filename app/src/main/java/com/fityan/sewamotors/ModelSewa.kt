package com.fityan.sewamotors

// 1. Ini adalah "Wadah" untuk satu data transaksi
data class Sewa(
    val noSewa: String,
    val nama: String,
    val alamat: String,
    val noIdentitas: String,
    val merk: String,
    val jenis: String,
    val paket: String,
    val durasi: Int,
    val total: Int
)

// 2. Ini adalah "Gudang" penyimpanan sementara (Singleton Object)
// Data di sini tidak akan hilang selama aplikasi tidak di-close total
object DataHistory {
    val listHistory = ArrayList<Sewa>()
}