package com.example.belajarmobile

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import android.content.res.Configuration
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.coroutines.delay

// Pertemuan 11 — Latihan 3, 4, 5:
// Memuat daftar pengguna dengan lifecycleScope.launch + withContext(Dispatchers.IO)
// serta satu blok try/catch/finally untuk menangani loading, sukses, dan error.
class UserListActivity : AppCompatActivity() {

    private lateinit var rvUsers: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var tvStatusUser: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_user_list)

        // Menghubungkan komponen XML
        rvUsers = findViewById(R.id.rvUsers)
        progressBar = findViewById(R.id.progressBar)
        tvStatusUser = findViewById(R.id.tvStatusUser)

        // Mengatur RecyclerView: 2 kolom saat Landscape, 1 kolom saat Portrait
        if (resources.configuration.orientation == Configuration.ORIENTATION_LANDSCAPE) {
            rvUsers.layoutManager = GridLayoutManager(this, 2)
        } else {
            rvUsers.layoutManager = LinearLayoutManager(this)
        }

        val btnSimulasiDelay = findViewById<Button>(R.id.btnSimulasiDelay)

        // Tugas Eksplorasi: Simulasi proses lama menggunakan Coroutine delay(3000)
        // Tombol kembali tetap berfungsi selama simulasi berlangsung (non-blocking).
        btnSimulasiDelay.setOnClickListener {
            lifecycleScope.launch {
                try {
                    progressBar.visibility = View.VISIBLE
                    tvStatusUser.text = "Memulai simulasi proses lama (3 detik)..."
                    btnSimulasiDelay.isEnabled = false

                    delay(3000)

                    tvStatusUser.text = "Simulasi selesai! Tombol kembali tetap responsif."
                    Toast.makeText(this@UserListActivity, "Simulasi Coroutine selesai", Toast.LENGTH_SHORT).show()
                } catch (e: Exception) {
                    tvStatusUser.text = "Simulasi error: ${e.message}"
                } finally {
                    progressBar.visibility = View.GONE
                    btnSimulasiDelay.isEnabled = true
                }
            }
        }

        // Mengambil data dari API menggunakan coroutine
        lifecycleScope.launch {
            try {
                // 1. State Loading
                progressBar.visibility = View.VISIBLE
                tvStatusUser.text = "Memuat data pengguna..."

                // 2. Eksekusi jaringan di Dispatchers.IO
                val users = withContext(Dispatchers.IO) {
                    RetrofitClient.api.getUsers()
                }

                // 3. State Sukses (kembali di Main thread)
                rvUsers.adapter = UserAdapter(users)
                tvStatusUser.text = "Data pengguna berhasil dimuat"
            } catch (e: Exception) {
                // 4. State Error
                tvStatusUser.text = "Gagal memuat data: ${e.message}"
                Toast.makeText(
                    this@UserListActivity,
                    "Periksa koneksi internet",
                    Toast.LENGTH_SHORT
                ).show()
            } finally {
                // ProgressBar selalu disembunyikan baik saat sukses maupun gagal
                progressBar.visibility = View.GONE
            }
        }
    }
}