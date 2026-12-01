package com.example.melekhovama_01_03

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment

class ResultFragment : Fragment(R.layout.fragment_result) {

    // Метод отображения результата расчёта и обработки возврата на главный экран
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvMeters = view.findViewById<TextView>(R.id.tvMeters)
        val tvFinalResult = view.findViewById<TextView>(R.id.tvFinalResult)
        val btnRegistration = view.findViewById<Button>(R.id.btnRegistration)

        val meters = arguments?.getString("meters")
        val result = arguments?.getString("result")

        tvMeters.text = "$meters м²"
        tvFinalResult.text = "$result руб."

        btnRegistration.setOnClickListener {
            parentFragmentManager.popBackStack(
                null,
                androidx.fragment.app.FragmentManager.POP_BACK_STACK_INCLUSIVE
            )

            parentFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, RegistrationFragment())
                .commit()
        }
    }
}