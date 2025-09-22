package com.example.parkview

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import androidx.navigation.fragment.findNavController

class ReproductorCamara : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_reproductor_camara, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val settingsIcon = view.findViewById<ImageView>(R.id.settings_icon)
        settingsIcon.setOnClickListener {
            findNavController().navigate(R.id.action_reproductorCamara_to_settings)
        }

        val btnPlay = view.findViewById<androidx.appcompat.widget.AppCompatButton>(R.id.btn_play)
        btnPlay.isSelected = true

        val btnCambiarCamara = view.findViewById<Button>(R.id.btn_cambiar_camara)
        btnCambiarCamara.setOnClickListener {
            findNavController().popBackStack()
        }
    }
}