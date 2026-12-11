package com.example.belajarmobile

import android.content.res.Configuration
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class CatatanActivity : AppCompatActivity() {

    private lateinit var db: AppDatabase
    private lateinit var rvCatatan: RecyclerView
    private lateinit var tvStatusCatatan: TextView
    private lateinit var etJudulCatatan: EditText
    private lateinit var etIsiCatatan: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_catatan)

        db = AppDatabase.getDatabase(this)

        rvCatatan = findViewById(R.id.rvCatatan)
        tvStatusCatatan = findViewById(R.id.tvStatusCatatan)
        etJudulCatatan = findViewById(R.id.etJudulCatatan)
        etIsiCatatan = findViewById(R.id.etIsiCatatan)
        val btnSimpanCatatan = findViewById<Button>(R.id.btnSimpanCatatan)

        // RecyclerView 2 columns in landscape, 1 in portrait
        if (resources.configuration.orientation == Configuration.ORIENTATION_LANDSCAPE) {
            rvCatatan.layoutManager = GridLayoutManager(this, 2)
        } else {
            rvCatatan.layoutManager = LinearLayoutManager(this)
        }

        // Load notes on start
        loadCatatan()

        btnSimpanCatatan.setOnClickListener {
            val judul = etJudulCatatan.text.toString().trim()
            val isi = etIsiCatatan.text.toString().trim()

            if (judul.isEmpty()) {
                etJudulCatatan.error = "Judul tidak boleh kosong"
                Toast.makeText(this, "Isi judul catatan terlebih dahulu", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            lifecycleScope.launch {
                try {
                    withContext(Dispatchers.IO) {
                        db.catatanDao().tambah(Catatan(judul = judul, isi = isi))
                    }
                    etJudulCatatan.text.clear()
                    etIsiCatatan.text.clear()
                    Toast.makeText(this@CatatanActivity, "Catatan berhasil disimpan", Toast.LENGTH_SHORT).show()
                    loadCatatan()
                } catch (e: Exception) {
                    Toast.makeText(this@CatatanActivity, "Gagal menyimpan: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun loadCatatan() {
        lifecycleScope.launch {
            try {
                val listCatatan = withContext(Dispatchers.IO) {
                    db.catatanDao().semua()
                }
                if (listCatatan.isEmpty()) {
                    tvStatusCatatan.text = "Belum ada catatan tersimpan"
                    rvCatatan.adapter = CatatanAdapter(emptyList()) {}
                } else {
                    tvStatusCatatan.text = "Total catatan: ${listCatatan.size}"
                    rvCatatan.adapter = CatatanAdapter(listCatatan) { catatan ->
                        // Delete note on click
                        hapusCatatan(catatan)
                    }
                }
            } catch (e: Exception) {
                tvStatusCatatan.text = "Gagal memuat catatan: ${e.message}"
            }
        }
    }

    private fun hapusCatatan(catatan: Catatan) {
        lifecycleScope.launch {
            try {
                withContext(Dispatchers.IO) {
                    db.catatanDao().hapus(catatan)
                }
                Toast.makeText(this@CatatanActivity, "Catatan dihapus", Toast.LENGTH_SHORT).show()
                loadCatatan()
            } catch (e: Exception) {
                Toast.makeText(this@CatatanActivity, "Gagal menghapus: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
