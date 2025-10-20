package com.example.apploja.ui.categories


import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.apploja.data.Categoria
import com.example.apploja.databinding.ItemCategoryBinding

class CategoriesAdapter(private val categories: List<Categoria>) : RecyclerView.Adapter<CategoriesAdapter.CategoryViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val binding = ItemCategoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CategoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        val category = categories[position]
        holder.bind(category)
    }

    override fun getItemCount(): Int = categories.size

    class CategoryViewHolder(private val binding: ItemCategoryBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(category: Categoria) {
            binding.textViewCategoryDesc.text = category.descricao
            Glide.with(itemView.context)
                .load(category.fotoUrl)
                .into(binding.imageViewCategory)
        }
    }
}
