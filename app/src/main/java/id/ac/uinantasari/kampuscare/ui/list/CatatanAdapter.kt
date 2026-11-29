package id.ac.uinantasari.kampuscare.ui.list

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import id.ac.uinantasari.kampuscare.data.Catatan
import id.ac.uinantasari.kampuscare.databinding.ItemCatatanBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class CatatanAdapter(private val onClick: (Long) -> Unit) : ListAdapter<Catatan, CatatanAdapter.Holder>(Diff) {
    object Diff : DiffUtil.ItemCallback<Catatan>() {
        override fun areItemsTheSame(oldItem: Catatan, newItem: Catatan) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Catatan, newItem: Catatan) = oldItem == newItem
    }
    inner class Holder(val b: ItemCatatanBinding) : RecyclerView.ViewHolder(b.root)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) = Holder(
        ItemCatatanBinding.inflate(LayoutInflater.from(parent.context), parent, false)
    )
    override fun onBindViewHolder(holder: Holder, position: Int) {
        val item = getItem(position)
        holder.b.itemTitle.text = item.judul
        holder.b.itemCategory.text = item.kategori
        holder.b.itemLocation.text = "Lokasi: ${item.lokasi}"
        holder.b.itemDate.text = SimpleDateFormat("dd MMM yyyy • HH:mm", Locale("id", "ID")).format(Date(item.waktuDibuat))
        holder.b.root.setOnClickListener { onClick(item.id) }
        holder.b.root.contentDescription = "Buka rincian ${item.judul}"
        holder.b.root.isClickable = true
    }
}
