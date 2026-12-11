package com.example.belajarmobile

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

// VERSI AKHIR Latihan 1-6 (Modul Praktikum Pertemuan 6)
// + penyimpanan otomatis SharedPreferences, input tahun lahir, tombol hapus data tersimpan,
// tombol lihat pengguna, dan tombol lihat kutipan.
class MainActivity : AppCompatActivity() {

    private val prefName = "profil_tersimpan_prefs"
    private val keyNama = "key_nama"
    private val keyEmail = "key_email"
    private val keyTahunLahir = "key_tahun_lahir"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val prefs = getSharedPreferences(prefName, Context.MODE_PRIVATE)

        // Hubungkan View di XML dengan kode Kotlin.
        val etNama = findViewById<EditText>(R.id.etNama)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etTahunLahir = findViewById<EditText>(R.id.etTahunLahir)
        val btnSimpan = findViewById<Button>(R.id.btnSimpan)
        val btnBatal = findViewById<Button>(R.id.btnBatal)
        val btnHapusData = findViewById<Button>(R.id.btnHapusData)
        val btnLihatPengguna = findViewById<Button>(R.id.btnLihatPengguna)
        val btnLihatKutipan = findViewById<Button>(R.id.btnLihatKutipan)
        val btnEksplorasiPerangkat = findViewById<Button>(R.id.btnEksplorasiPerangkat)
        val tvStatus = findViewById<TextView>(R.id.tvStatus)

        // Muat otomatis data yang tersimpan saat aplikasi dibuka / di-run ulang.
        val tersimpanNama = prefs.getString(keyNama, "").orEmpty()
        val tersimpanEmail = prefs.getString(keyEmail, "").orEmpty()
        val tersimpanTahunLahir = prefs.getString(keyTahunLahir, "").orEmpty()

        if (tersimpanNama.isNotEmpty() || tersimpanEmail.isNotEmpty() || tersimpanTahunLahir.isNotEmpty()) {
            etNama.setText(tersimpanNama)
            etEmail.setText(tersimpanEmail)
            etTahunLahir.setText(tersimpanTahunLahir)
            tvStatus.text = "Data tersimpan dimuat otomatis"
        }

        // Klik Simpan -> simpan ke SharedPreferences, beri umpan balik,
        // lalu pindah ke SecondActivity sambil membawa nama, email, & tahun lahir.
        btnSimpan.setOnClickListener {
            val nama = etNama.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val tahunLahir = etTahunLahir.text.toString().trim()

            if (nama.isEmpty()) {
                etNama.error = "Nama tidak boleh kosong"
                Toast.makeText(this, "Isi nama dulu, ya", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            prefs.edit()
                .putString(keyNama, nama)
                .putString(keyEmail, email)
                .putString(keyTahunLahir, tahunLahir)
                .apply()

            tvStatus.text = "Profil disimpan: $nama"
            Toast.makeText(this, "Halo, $nama!", Toast.LENGTH_SHORT).show()

            val intent = Intent(this, SecondActivity::class.java)
            intent.putExtra(SecondActivity.EXTRA_NAMA, nama)
            intent.putExtra(SecondActivity.EXTRA_EMAIL, email)
            intent.putExtra(SecondActivity.EXTRA_TAHUN_LAHIR, tahunLahir)
            startActivity(intent)
        }

        // Klik Batal -> kosongkan formulir di layar.
        btnBatal.setOnClickListener {
            etNama.text.clear()
            etEmail.text.clear()
            etTahunLahir.text.clear()
            tvStatus.text = ""
            etNama.requestFocus()
            Toast.makeText(this, "Formulir dibersihkan", Toast.LENGTH_SHORT).show()
        }

        // Klik Hapus Data Tersimpan -> hapus dari SharedPreferences & kosongkan layar.
        btnHapusData.setOnClickListener {
            prefs.edit().clear().apply()
            etNama.text.clear()
            etEmail.text.clear()
            etTahunLahir.text.clear()
            tvStatus.text = "Data tersimpan telah dihapus"
            etNama.requestFocus()
            Toast.makeText(this, "Data tersimpan dihapus", Toast.LENGTH_SHORT).show()
        }

        // Klik Lihat Pengguna -> pindah ke UserListActivity untuk ambil data dari API.
        btnLihatPengguna.setOnClickListener {
            val intent = Intent(this, UserListActivity::class.java)
            startActivity(intent)
        }

        // Klik Lihat Kutipan -> pindah ke QuoteListActivity untuk ambil data kutipan dari API.
        btnLihatKutipan.setOnClickListener {
            val intent = Intent(this, QuoteListActivity::class.java)
            startActivity(intent)
        }

        // Klik Eksplorasi Perangkat -> pindah ke DeviceFeatureActivity (Kamera, Lokasi, Notifikasi).
        btnEksplorasiPerangkat.setOnClickListener {
            val intent = Intent(this, DeviceFeatureActivity::class.java)
            startActivity(intent)
        }

        // Tekan lama tombol Simpan -> tampilkan petunjuk.
        btnSimpan.setOnLongClickListener {
            tvStatus.text = "Tekan biasa tombol Simpan untuk menyimpan & pindah layar"
            true
        }
    }
}