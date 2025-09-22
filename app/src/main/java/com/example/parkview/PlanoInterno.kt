package com.example.parkview

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.appcompat.widget.AppCompatButton
import androidx.navigation.fragment.findNavController

class PlanoInterno : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_plano_interno, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val settingsIcon = view.findViewById<ImageView>(R.id.settings_icon)
        settingsIcon.setOnClickListener {
            findNavController().navigate(R.id.action_planoInterno_to_settings)
        }

        val btnActualizar = view.findViewById<AppCompatButton>(R.id.btn_actualizar_ubicacion)
        btnActualizar.isSelected = true

        val btnRegresar = view.findViewById<AppCompatButton>(R.id.btn_regresar_plano)
        btnRegresar.setOnClickListener {
            findNavController().popBackStack()
        }

        val btnVerCamaras = view.findViewById<AppCompatButton>(R.id.btn_ver_camaras_plano)
        btnVerCamaras.setOnClickListener {
            findNavController().navigate(R.id.action_planoInterno_to_camaras)
        }
    }
}