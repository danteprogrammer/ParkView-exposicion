package com.example.parkview

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class Register : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Infla el layout para este fragmento
        return inflater.inflate(R.layout.fragment_register, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Encuentra el botón principal "Registrarse"
        val btnRegister = view.findViewById<Button>(R.id.btn_register)

        // Asigna la acción de clic para ir a Login
        btnRegister.setOnClickListener {
            // Se le pide al NavController que navegue a la pantalla de Login
            findNavController().navigate(R.id.action_register_to_login)
        }

        // Encuentra el texto "¿Tienes una cuenta?"
        val tvHaveAccount = view.findViewById<TextView>(R.id.tv_have_account)

        // Asigna la acción de clic para ir a Login
        tvHaveAccount.setOnClickListener {
            // Se le pide al NavController que navegue a la pantalla de Login
            findNavController().navigate(R.id.action_register_to_login)
        }
    }
}