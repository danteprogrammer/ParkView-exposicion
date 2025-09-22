package com.example.parkview

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.navigation.fragment.findNavController
import com.google.firebase.auth.FirebaseAuth

class Login : Fragment() {

    private lateinit var auth: FirebaseAuth

    // Declarar las vistas
    private lateinit var etEmailLogin: EditText
    private lateinit var etPasswordLogin: EditText
    private lateinit var btnLogin: Button
    private lateinit var btnGoToRegister: Button // Asumo que tienes un botón para ir a registro

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_login, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Inicializar Firebase Auth
        auth = FirebaseAuth.getInstance()

        // Referenciar los elementos de la UI con los IDs correctos
        etEmailLogin = view.findViewById(R.id.et_email_login)
        etPasswordLogin = view.findViewById(R.id.et_password_login)
        btnLogin = view.findViewById(R.id.btn_login)
        btnGoToRegister = view.findViewById(R.id.btn_register) // ID del botón para ir a registro

        // Listener para el botón de Iniciar Sesión
        btnLogin.setOnClickListener {
            val email = etEmailLogin.text.toString().trim()
            val password = etPasswordLogin.text.toString().trim()

            if (validateInput(email, password)) {
                auth.signInWithEmailAndPassword(email, password)
                    .addOnCompleteListener(requireActivity()) { task ->
                        if (task.isSuccessful) {
                            // Inicio de sesión exitoso
                            // Firebase Authentication maneja la persistencia de sesión automáticamente
                            Toast.makeText(context, "Inicio de sesión exitoso.", Toast.LENGTH_SHORT).show()
                            // Navega al dashboard (gestionaremos la carga del nombre en el dashboard)
                            findNavController().navigate(R.id.action_login_to_dashboard)
                        } else {
                            // Si el inicio de sesión falla
                            Toast.makeText(context, "Error en el inicio de sesión: ${task.exception?.message}",
                                Toast.LENGTH_LONG).show()
                        }
                    }
            }
        }

        // Listener para el botón de ir a la pantalla de registro
        btnGoToRegister.setOnClickListener {
            findNavController().navigate(R.id.action_login_to_register)
        }
    }

    // Método de validación para el login
    private fun validateInput(email: String, pass: String): Boolean {
        if (email.isEmpty()) {
            Toast.makeText(context, "Por favor, ingresa tu correo electrónico.", Toast.LENGTH_SHORT).show()
            etEmailLogin.error = "Campo requerido"
            return false
        }
        if (pass.isEmpty()) {
            Toast.makeText(context, "Por favor, ingresa tu contraseña.", Toast.LENGTH_SHORT).show()
            etPasswordLogin.error = "Campo requerido"
            return false
        }
        return true
    }
}