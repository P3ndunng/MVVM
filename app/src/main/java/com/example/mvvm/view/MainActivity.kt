package com.example.mvvm.view

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.mvvm.R
import com.example.mvvm.viewmodel.CalculatorViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var calculatorViewModel: CalculatorViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        calculatorViewModel = ViewModelProvider(this)[CalculatorViewModel::class.java]

        val text: TextView = findViewById(R.id.text)
        val number1: EditText = findViewById(R.id.number_1)
        val number2: EditText = findViewById(R.id.number_2)
        val btnCalculate: Button = findViewById(R.id.btn_calculate)

        btnCalculate.setOnClickListener {
            val num1: Int = number1.text.toString().toIntOrNull() ?:0
            val num2: Int = number2.text.toString().toIntOrNull() ?:0
            val res =calculatorViewModel.calculate(num1, num2)

            text.text = "${res.result}"
        }
    }
}