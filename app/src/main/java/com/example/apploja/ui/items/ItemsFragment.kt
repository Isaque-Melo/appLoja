package com.example.apploja.ui.items

import android.app.AlertDialog
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import com.example.apploja.R
import com.example.apploja.data.Item
import com.example.apploja.databinding.FragmentItemsBinding
import com.example.apploja.network.RetrofitClient
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.launch

class ItemsFragment : Fragment() {

    private var _binding: FragmentItemsBinding? = null
    private val binding get() = _binding!!
    private lateinit var firebaseAuth: FirebaseAuth
    private lateinit var firestore: FirebaseFirestore

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentItemsBinding.inflate(inflater, container, false)
        firebaseAuth = FirebaseAuth.getInstance()
        firestore = FirebaseFirestore.getInstance()
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        fetchItems()
    }

    private fun setupRecyclerView() {
        binding.recyclerViewItems.layoutManager = GridLayoutManager(context, 2)
    }

    private fun fetchItems() {
        lifecycleScope.launch {
            try {
                val response = RetrofitClient.instance.getDados()
                if (response.isSuccessful) {
                    response.body()?.let {
                        binding.recyclerViewItems.adapter = ItemsAdapter(it.itens) { item ->
                            handleItemClick(item)
                        }
                    }
                } else {
                    Toast.makeText(context, "Erro ao carregar itens", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Log.e("ItemsFragment", "Falha na requisição: ${e.message}")
                Toast.makeText(context, "Falha na conexão: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun handleItemClick(item: Item) {
        val currentUser = firebaseAuth.currentUser
        if (currentUser == null) {
            Toast.makeText(context, "Você precisa estar logado para comprar.", Toast.LENGTH_LONG).show()
            findNavController().navigate(R.id.navigation_login)
            return
        }

        AlertDialog.Builder(requireContext())
            .setTitle("Confirmar Compra")
            .setMessage("Deseja comprar o item '${item.nome}' por R$${item.valor}?")
            .setPositiveButton("Confirmar") { _, _ ->
                registrarCompra(item, currentUser.uid)
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    private fun registrarCompra(item: Item, userId: String) {
        val compra = hashMapOf(
            "itemId" to item.id,
            "nome" to item.nome,
            "valor" to item.valor,
            "timestamp" to System.currentTimeMillis()
        )

        firestore.collection("usuarios").document(userId).collection("compras")
            .add(compra)
            .addOnSuccessListener {
                Toast.makeText(context, "Compra de '${item.nome}' registrada com sucesso!", Toast.LENGTH_SHORT).show()
            }
            .addOnFailureListener { e ->
                Toast.makeText(context, "Erro ao registrar compra: ${e.message}", Toast.LENGTH_LONG).show()
            }
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
