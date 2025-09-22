package com.example.parkview

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.navigation.fragment.findNavController

class Camaras : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_camaras, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnVerCamaraPasillo = view.findViewById<Button>(R.id.btn_ver_camara_pasillo)
        btnVerCamaraPasillo.isSelected = true
        btnVerCamaraPasillo.setOnClickListener {
            // Navega a la pantalla del reproductor de cámara
            findNavController().navigate(R.id.action_camaras_to_reproductorCamara)
        }

        val btnRegresar = view.findViewById<androidx.appcompat.widget.AppCompatButton>(R.id.btn_regresar_camaras)
        btnRegresar.setOnClickListener {
            // Esta línea hace que la app vuelva a la pantalla anterior
            findNavController().popBackStack()
        }

        // El otro botón está deshabilitado, pero aquí podrías añadir lógica
        // y un `popBackStack()` para un botón de "Regresar" si lo añades al layout.
    }
}