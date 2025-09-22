package com.example.parkview

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.appcompat.widget.AppCompatButton
import androidx.navigation.fragment.findNavController

class dashboard : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Infla el layout para este fragmento
        return inflater.inflate(R.layout.fragment_dashboard, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Referencias a los botones
        val btnSaveLocation = view.findViewById<AppCompatButton>(R.id.btn_save_location)
        val btnSeeCar = view.findViewById<AppCompatButton>(R.id.btn_see_car)
        val btnSeeCameras = view.findViewById<AppCompatButton>(R.id.btn_see_cameras)

        // Lista para manejar los botones fácilmente
        val buttons = listOf(btnSaveLocation, btnSeeCar, btnSeeCameras)

        // Por defecto, seleccionamos el primer botón al iniciar
        btnSaveLocation.isSelected = true

        // Lógica para el click
        buttons.forEach { button ->
            button.setOnClickListener {
                // 1. Quita la selección de todos los botones
                buttons.forEach { it.isSelected = false }
                // 2. Selecciona solo el botón que fue presionado
                it.isSelected = true

                when (it.id) {
                    R.id.btn_save_location -> {
                        findNavController().navigate(R.id.action_dashboard_to_save_location)
                    }
                    R.id.btn_see_car -> {
                        findNavController().navigate(R.id.action_dashboard_to_see_car)
                    }
                    R.id.btn_see_cameras -> {
                        findNavController().navigate(R.id.action_dashboard_to_camaras)
                    }
                    // Puedes agregar el caso para btn_see_cameras aquí en el futuro
                }
                // Aquí puedes agregar la navegación a las otras pantallas
                // cuando el usuario presione un botón. Por ejemplo:
                // when (it.id) {
                //     R.id.btn_save_location -> findNavController().navigate(...)
                //     R.id.btn_see_car -> findNavController().navigate(...)
                // }
            }
        }
    }
}