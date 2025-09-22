package com.example.parkview

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.appcompat.widget.AppCompatButton
import androidx.navigation.fragment.findNavController


class see_car : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_see_car, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val settingsIcon = view.findViewById<ImageView>(R.id.settings_icon)
        settingsIcon.setOnClickListener {
            findNavController().navigate(R.id.action_see_car_to_settings)
        }

        val btnReturn = view.findViewById<AppCompatButton>(R.id.btn_return)
        btnReturn.setOnClickListener {
            findNavController().popBackStack()
        }

        val btnGoogleMaps = view.findViewById<AppCompatButton>(R.id.btn_google_maps)
        val btnInternalMap = view.findViewById<AppCompatButton>(R.id.btn_internal_map)
        val btnSeeCameras = view.findViewById<AppCompatButton>(R.id.btn_see_cameras_details)

        btnGoogleMaps.setOnClickListener {
            findNavController().navigate(R.id.action_see_car_to_googleMaps)
        }

        btnInternalMap.setOnClickListener {
            findNavController().navigate(R.id.action_see_car_to_planoInterno)
        }

        btnSeeCameras.setOnClickListener {
            findNavController().navigate(R.id.action_see_car_to_camaras)
        }

        btnGoogleMaps.isSelected = true
    }
}