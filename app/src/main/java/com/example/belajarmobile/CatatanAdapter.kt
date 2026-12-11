package com.example.belajarmobile

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CatatanAdapter(
    private val listCatatan: List<Catatan>,
    private val onDeleteClick: (Catatan) -> Unit
) : RecyclerView.Adapter<CatatanAdapter.CatatanViewHolder>() {

    class CatatanViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvJudulItem: TextView = itemView.findViewById(R.id.tvJudulItem)
        val tvIsiItem: TextView = itemView.findViewById(R.id.tvIsiItem)
        val btnHapusItem: Button = itemView.findViewById(R.id.btnHapusItem)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CatatanViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_catatan, parent, false)
        return CatatanViewHolder(view)
    }

    override fun onBindViewHolder(holder: CatatanViewHolder, position: Int) {
        val catatan = listCatatan[position]
        holder.tvJudulItem.text = catatan.judul
        holder.tvIsiItem.text = catatan.isi
        holder.btnHapusItem.setOnClickListener {
            onDeleteClick(catatan)
        }
    }

    override fun getItemCount(): Int = listCatatan.size
}
