package com.example.apploja.data

import com.google.gson.annotations.SerializedName

// Estrutura principal do JSON
data class Dados(
    val itens: List<Item>,
    val categorias: List<Categoria>
)

// Modelo para um item de compra
data class Item(
    val id: Int,
    val nome: String,
    val valor: Double,
    @SerializedName("foto_url") val fotoUrl: String
)

// Modelo para uma categoria
data class Categoria(
    val id: Int,
    val descricao: String,
    @SerializedName("foto_url") val fotoUrl: String
)
