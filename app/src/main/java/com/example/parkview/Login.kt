package com.example.parkview

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class Login : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_login, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Encuentra el botón principal "Iniciar Sesión" (por ahora sin funcionalidad)
        val btnLogin = view.findViewById<Button>(R.id.btn_login)
        btnLogin.setOnClickListener {
            findNavController().navigate(R.id.action_login_to_dashboard)
        }

        // Encuentra el texto "¿Olvidaste tu contraseña?" (por ahora sin funcionalidad)
        val tvForgotPassword = view.findViewById<TextView>(R.id.tv_forgot_password)
        tvForgotPassword.setOnClickListener {
            // Aquí iría la navegación a una pantalla de "olvidé mi contraseña"
        }

        // Encuentra el nuevo botón "Registrarse" dentro del CardView
        val btnToRegister = view.findViewById<Button>(R.id.btn_register_card)

        // Asigna la acción de clic para navegar a la pantalla de Registro
        btnToRegister.setOnClickListener {
            findNavController().navigate(R.id.action_login_to_register)
        }
    }
}