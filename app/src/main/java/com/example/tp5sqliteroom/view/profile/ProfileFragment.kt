package com.example.tp5sqliteroom.view.profile

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.tp5sqliteroom.databinding.FragmentProfileBinding
import com.example.tp5sqliteroom.model.Curso
import com.example.tp5sqliteroom.model.Usuario
import com.example.tp5sqliteroom.view.ProfileViewModel
import com.example.tp5sqliteroom.view.register.RegisterFragmentDirections
import kotlinx.coroutines.launch

class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    private val viewModel: ProfileViewModel by viewModels()
    private val args: ProfileFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        lifecycleScope.launch {
            viewModel.carregarDados(args.userId)
        }

        viewModel.usuario.observe(viewLifecycleOwner) { usuario ->
            usuario?.let {
                binding.etNome.setText(it.nome)
                binding.etIdade.setText(it.idade.toString())
                binding.etTelefone.setText(it.telefone)
            }
        }

        viewModel.curso.observe(viewLifecycleOwner) { curso ->
            curso?.let {
                binding.etNomeCurso.setText(it.nome)
            }
        }

        binding.btnUpdate.setOnClickListener {
            val nome = binding.etNome.text.toString()
            val idade = binding.etIdade.text.toString()
            val telefone = binding.etTelefone.text.toString()
            val nomeCurso = binding.etNomeCurso.text.toString()

            if (nome.isNotEmpty() && idade.isNotEmpty() && telefone.isNotEmpty()) {
                val usuarioAtual = viewModel.usuario.value
                val cursoAtual = viewModel.curso.value

                lifecycleScope.launch {
                    usuarioAtual?.let {
                        val usuarioAtualizado = it.copy(nome = nome, idade = idade.toInt(), telefone = telefone)
                        viewModel.atualizarUsuario(usuarioAtualizado)
                    }

                    val curso = cursoAtual?.copy(
                        nome = nomeCurso
                    ) ?: Curso(
                        usuarioId = args.userId,
                        nome = nomeCurso
                    )
                    viewModel.atualizarCurso(curso)

                    Toast.makeText(requireContext(), "Perfil atualizado", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(requireContext(), "Preencha todos os campos do usuário", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnLogout.setOnClickListener {
            findNavController().navigate(ProfileFragmentDirections.actionProfileFragmentToLoginFragment())
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
