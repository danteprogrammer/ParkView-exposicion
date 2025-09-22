package com.example.parkview

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.navigation.fragment.findNavController

class ReproductorCamara : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_reproductor_camara, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnPlay = view.findViewById<androidx.appcompat.widget.AppCompatButton>(R.id.btn_play)
        btnPlay.isSelected = true
        // El botón "Cambiar Cámara" te llevará de vuelta a la lista de cámaras.
        val btnCambiarCamara = view.findViewById<Button>(R.id.btn_cambiar_camara)
        btnCambiarCamara.setOnClickListener {
            findNavController().popBackStack()
        }

        // Aquí puedes añadir la lógica para los demás botones (Play, Pause, etc.)
    }
}