package com.example.belajarmobile

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar

// VERSI AKHIR Latihan 5-6 (Modul Praktikum Pertemuan 6):
// menerima extra dari MainActivity, menampilkan label "Informasi Tersimpan"
// beserta data nama, email, & tahun lahir, dan menyediakan tombol Kembali.
class SecondActivity : AppCompatActivity() {

    companion object {
        // Kunci extra — dipakai bersama oleh pengirim (MainActivity)
        // dan penerima (kelas ini) agar tidak salah ketik.
        const val EXTRA_NAMA = "extra_nama"
        const val EXTRA_EMAIL = "extra_email"
        const val EXTRA_TAHUN_LAHIR = "EXTRA_TAHUN_LAHIR"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val tvLabelTersimpan = findViewById<TextView>(R.id.tvLabelTersimpan)
        val tvNamaDiterima = findViewById<TextView>(R.id.tvNamaDiterima)
        val tvEmailDiterima = findViewById<TextView>(R.id.tvEmailDiterima)
        val tvTahunLahirDiterima = findViewById<TextView>(R.id.tvTahunLahirDiterima)
        val btnKembali = findViewById<Button>(R.id.btnKembali)

        // Tampilkan label "Informasi Tersimpan" di halaman kedua.
        tvLabelTersimpan.text = "🌷 Informasi Tersimpan 🌷"

        // Latihan 5: ambil data dari Intent. getStringExtra bisa null
        // bila kunci tidak ditemukan — siapkan teks cadangan dengan ?:.
        val nama = intent.getStringExtra(EXTRA_NAMA)
        val email = intent.getStringExtra(EXTRA_EMAIL)
        val tahunLahir = intent.getStringExtra(EXTRA_TAHUN_LAHIR).orEmpty()

        tvNamaDiterima.text = nama ?: "(nama tidak terkirim)"
        tvEmailDiterima.text = if (!email.isNullOrBlank()) email else "(email tidak terkirim)"

        if (tahunLahir.isNotBlank()) {
            val tahunInt = tahunLahir.toIntOrNull()
            val tahunSekarang = Calendar.getInstance().get(Calendar.YEAR)
            if (tahunInt != null && tahunInt in 1900..tahunSekarang) {
                val umur = tahunSekarang - tahunInt
                val kategori = if (umur >= 17) "Dewasa" else "Remaja/Anak"
                tvTahunLahirDiterima.text = "Lahir $tahunLahir • $umur tahun ($kategori)"
            } else {
                tvTahunLahirDiterima.text = "Tahun Lahir: $tahunLahir"
            }
        } else {
            tvTahunLahirDiterima.text = "Tahun Lahir: -"
        }

        // Latihan 6: tombol Kembali menutup layar ini.
        btnKembali.setOnClickListener {
            finish()
        }
    }
}