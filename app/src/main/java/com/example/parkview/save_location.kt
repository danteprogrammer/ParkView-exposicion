package com.example.parkview

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.AppCompatButton
import androidx.navigation.fragment.findNavController


class save_location : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Infla el layout para este fragmento
        return inflater.inflate(R.layout.fragment_save_location, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Referencia al botón de cancelar
        val btnCancel = view.findViewById<AppCompatButton>(R.id.btn_cancel)

        // Configurar el click listener para el botón cancelar
        btnCancel.setOnClickListener {
            // Esta acción navega hacia atrás en la pila de fragmentos,
            // volviendo efectivamente al dashboard.
            findNavController().popBackStack()
        }

        // Aquí puedes agregar la lógica para el botón de confirmar en el futuro
        val btnConfirm = view.findViewById<AppCompatButton>(R.id.btn_confirm_save)
        btnConfirm.isSelected = true // Para que aparezca azul por defecto
    }
}