package com.example.mvvm.viewmodel

import androidx.lifecycle.ViewModel
import com.example.mvvm.model.CalculatorModel

class CalculatorViewModel : ViewModel() {
    fun calculate(number1: Int, number2: Int): CalculatorModel{
        val result = number1 + number2
        return CalculatorModel(number1, number2, result)
    }
}