package com.example.apploja.ui.login



import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.apploja.R
import com.example.apploja.databinding.FragmentLoginBinding
import com.google.firebase.auth.FirebaseAuth

class LoginFragment : Fragment() {

    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!
    private lateinit var firebaseAuth: FirebaseAuth

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        firebaseAuth = FirebaseAuth.getInstance()
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        checkUserStatus()

        binding.buttonLogin.setOnClickListener {
            performLogin()
        }

        binding.buttonRegister.setOnClickListener {
            performRegister()
        }
    }

    private fun checkUserStatus() {
        if (firebaseAuth.currentUser != null) {
            Toast.makeText(context, "Usuário já logado: ${firebaseAuth.currentUser?.email}", Toast.LENGTH_SHORT).show()
            findNavController().navigate(R.id.navigation_items)
        }
    }

    private fun performLogin() {
        val email = binding.editTextEmail.text.toString().trim()
        val password = binding.editTextPassword.text.toString().trim()

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(context, "Preencha todos os campos.", Toast.LENGTH_SHORT).show()
            return
        }

        firebaseAuth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    Toast.makeText(context, "Login bem-sucedido!", Toast.LENGTH_SHORT).show()
                    findNavController().navigate(R.id.navigation_items)
                } else {
                    Toast.makeText(context, "Falha no login: ${task.exception?.message}", Toast.LENGTH_LONG).show()
                }
            }
    }

    private fun performRegister() {
        val email = binding.editTextEmail.text.toString().trim()
        val password = binding.editTextPassword.text.toString().trim()

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(context, "Preencha todos os campos.", Toast.LENGTH_SHORT).show()
            return
        }

        firebaseAuth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    Toast.makeText(context, "Registro bem-sucedido! Faça o login.", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(context, "Falha no registro: ${task.exception?.message}", Toast.LENGTH_LONG).show()
                }
            }
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
