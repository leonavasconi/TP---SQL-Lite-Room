package com.example.tp5sqliteroom.view.register

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.tp5sqliteroom.databinding.FragmentRegisterBinding
import com.example.tp5sqliteroom.model.Curso
import com.example.tp5sqliteroom.model.Usuario
import com.example.tp5sqliteroom.view.register.RegisterFragmentDirections
import com.example.tp5sqliteroom.view.RegisterViewModel
import kotlinx.coroutines.launch

class RegisterFragment : Fragment() {

    private var _binding: FragmentRegisterBinding? = null
    private val binding get() = _binding!!

    private val viewModel: RegisterViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRegisterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnRegister.setOnClickListener {
            val email = binding.txtEmail.text.toString()
            val senha = binding.txtSenha.text.toString()
            val nome = binding.etNome.text.toString()
            val idade = binding.etIdade.text.toString()
            val telefone = binding.etTelefone.text.toString()
            val nomeCurso = binding.etNomeCurso.text.toString()

            if (email.isNotEmpty() && senha.isNotEmpty() && nome.isNotEmpty() && idade.isNotEmpty() && telefone.isNotEmpty() && nomeCurso.isNotEmpty()) {
                val usuario = Usuario(
                    email = email,
                    senha = senha,
                    nome = nome,
                    idade = idade.toInt(),
                    telefone = telefone
                )
                val curso = Curso(nome = nomeCurso, usuarioId = 0)

                lifecycleScope.launch {
                    viewModel.registrar(usuario, curso)
                    Toast.makeText(requireContext(), "Cadastro realizado com sucesso", Toast.LENGTH_SHORT).show()
                    findNavController().navigate(RegisterFragmentDirections.actionRegisterFragmentToLoginFragment())
                }
            } else {
                Toast.makeText(requireContext(), "Preencha todos os campos", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
