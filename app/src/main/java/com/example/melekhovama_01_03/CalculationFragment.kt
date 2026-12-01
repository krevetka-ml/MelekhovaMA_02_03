package com.example.melekhovama_01_03

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment

class CalculationFragment : Fragment(R.layout.fragment_calculation) {

    // Метод настройки элементов экрана и обработки действий пользователя
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val spApartment = view.findViewById<Spinner>(R.id.spApartment)
        val etMeters = view.findViewById<EditText>(R.id.etMeters)
        val btnCalculate = view.findViewById<Button>(R.id.btnCalculate)
        val ivBack = view.findViewById<ImageView>(R.id.ivBack)
        val tvBack = view.findViewById<TextView>(R.id.tvBack)

        val adapter = ArrayAdapter(
            requireContext(),
            R.layout.spinner_item,
            resources.getStringArray(R.array.apartment_types)
        )

        adapter.setDropDownViewResource(R.layout.spinner_dropdown_item)
        spApartment.adapter = adapter

        ivBack.setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        tvBack.setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        btnCalculate.setOnClickListener {

            val input = etMeters.text.toString().trim().replace(',', '.')
            val meters = input.toDoubleOrNull()

            if (meters != null && meters > 0) {

                val apartment = spApartment.selectedItem.toString()

                val price = 100000.0

                val result = when (spApartment.selectedItemPosition) {
                    0 -> price * meters * 1.4
                    1 -> price * meters
                    2 -> price * meters * 0.8
                    3 -> price * meters * 1.1
                    else -> 0.0
                }

                val bundle = Bundle()
                bundle.putString("meters", meters.toString())
                bundle.putString("result", result.toString())
                bundle.putString("apartment", apartment)

                val fragment = ResultFragment()
                fragment.arguments = bundle

                parentFragmentManager.beginTransaction()
                    .replace(R.id.fragmentContainer, fragment)
                    .addToBackStack(null)
                    .commit()

            } else {
                Toast.makeText(
                    requireContext(),
                    "Введите корректное количество метров",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}