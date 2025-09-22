package com.example.parkview

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.google.firebase.auth.FirebaseAuth

class Bienvenida : Fragment() {

    private lateinit var auth: FirebaseAuth

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Infla el layout para este fragmento
        return inflater.inflate(R.layout.fragment_bienvenida, container, false)
    }

    override fun onStart() {
        super.onStart()

        auth = FirebaseAuth.getInstance()

        // =================================================================
        // VERIFICACIÓN DE SESIÓN: Esto se ejecuta en cuanto la pantalla es visible
        // =================================================================
        if (auth.currentUser != null) {
            // Si el usuario ya inició sesión, lo mandamos directo al dashboard
            findNavController().navigate(R.id.action_bienvenida_to_dashboard)
        }
        // Si no hay usuario (auth.currentUser es null), no hacemos nada aquí
        // y dejamos que la pantalla se muestre normalmente con sus botones.
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // =================================================================
        // LÓGICA DE BOTONES: Esto solo se necesita si el usuario NO ha iniciado sesión
        // y por lo tanto, la pantalla de bienvenida es visible.
        // =================================================================

        // Encuentra el botón de "Iniciar Sesión" por su ID
        val btnIniciarSesion = view.findViewById<Button>(R.id.btn_iniciar_sesion)

        // Asigna la acción de clic para navegar a la pantalla de Login
        btnIniciarSesion.setOnClickListener {
            findNavController().navigate(R.id.action_bienvenida_to_login)
        }

        // Encuentra el TextView de "Regístrate" por su ID
        val tvRegistrate = view.findViewById<TextView>(R.id.tv_registrate)

        // Asigna la acción de clic para navegar a la pantalla de Registro
        tvRegistrate.setOnClickListener {
            findNavController().navigate(R.id.action_bienvenida_to_register)
        }
    }
}