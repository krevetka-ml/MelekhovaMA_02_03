package com.example.melekhovama_01_03

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment

class RegistrationFragment : Fragment(R.layout.fragment_registration) {

    // Метод настройки элементов экрана и обработки входа пользователя
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val etLogin = view.findViewById<EditText>(R.id.etLogin)
        val etPassword = view.findViewById<EditText>(R.id.etPassword)
        val btnLogin = view.findViewById<Button>(R.id.btnLogin)

        val preferences = requireActivity().getSharedPreferences(
            "UserData",
            android.content.Context.MODE_PRIVATE
        )

        btnLogin.setOnClickListener {
            val login = etLogin.text.toString()
            val password = etPassword.text.toString()

            if (login.isNotEmpty() && password.isNotEmpty()) {

                val savedLogin = preferences.getString("login", null)
                val savedPassword = preferences.getString("password", null)

                if (savedLogin == null) {
                    preferences.edit()
                        .putString("login", login)
                        .putString("password", password)
                        .apply()

                    Toast.makeText(
                        requireContext(),
                        "Регистрация успешна",
                        Toast.LENGTH_SHORT
                    ).show()

                    parentFragmentManager.beginTransaction()
                        .replace(R.id.fragmentContainer, CalculationFragment())
                        .addToBackStack(null)
                        .commit()

                } else if (login == savedLogin && password == savedPassword) {

                    parentFragmentManager.beginTransaction()
                        .replace(R.id.fragmentContainer, CalculationFragment())
                        .addToBackStack(null)
                        .commit()

                } else {
                    Toast.makeText(
                        requireContext(),
                        "Неверный логин или пароль",
                        Toast.LENGTH_SHORT
                    ).show()
                }

            } else {
                Toast.makeText(
                    requireContext(),
                    "Заполните все поля",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}