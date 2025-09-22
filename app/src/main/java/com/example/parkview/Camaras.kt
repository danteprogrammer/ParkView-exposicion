package com.example.parkview

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import androidx.navigation.fragment.findNavController

class Camaras : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_camaras, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val settingsIcon = view.findViewById<ImageView>(R.id.settings_icon)
        settingsIcon.setOnClickListener {
            findNavController().navigate(R.id.action_camaras_to_settings)
        }

        val btnVerCamaraPasillo = view.findViewById<Button>(R.id.btn_ver_camara_pasillo)
        btnVerCamaraPasillo.isSelected = true
        btnVerCamaraPasillo.setOnClickListener {
            findNavController().navigate(R.id.action_camaras_to_reproductorCamara)
        }

        val btnRegresar = view.findViewById<androidx.appcompat.widget.AppCompatButton>(R.id.btn_regresar_camaras)
        btnRegresar.setOnClickListener {
            findNavController().popBackStack()
        }
    }
}