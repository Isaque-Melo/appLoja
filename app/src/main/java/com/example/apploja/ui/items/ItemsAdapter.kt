package com.example.apploja.ui.items

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.apploja.data.Item
import com.example.apploja.databinding.ItemProductBinding
import java.text.NumberFormat
import java.util.Locale

class ItemsAdapter(
    private val items: List<Item>,
    private val onItemClicked: (Item) -> Unit
) : RecyclerView.Adapter<ItemsAdapter.ItemViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemViewHolder {
        val binding = ItemProductBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ItemViewHolder, position: Int) {
        val item = items[position]
        holder.bind(item)
        holder.itemView.setOnClickListener {
            onItemClicked(item)
        }
    }

    override fun getItemCount(): Int = items.size

    class ItemViewHolder(private val binding: ItemProductBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: Item) {
            binding.textViewProductName.text = item.nome

            val format: NumberFormat = NumberFormat.getCurrencyInstance(Locale("pt", "BR"))
            binding.textViewProductPrice.text = format.format(item.valor)

            Glide.with(itemView.context)
                .load(item.fotoUrl)
                .into(binding.imageViewProduct)
        }
    }
}
