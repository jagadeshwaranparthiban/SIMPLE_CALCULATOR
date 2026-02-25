package com.example.simplecalculator

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var display: TextView

    private var firstNumber = ""
    private var secondNumber = ""
    private var operator = ""
    private var isOperatorClicked = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        display = findViewById(R.id.display)
    }

    fun onButtonClick(view: View) {
        val button = view as Button
        val value = button.text.toString()

        when (value) {
            "C" -> {
                firstNumber = ""
                secondNumber = ""
                operator = ""
                isOperatorClicked = false
                display.text = "0"
            }

            "+", "-", "*", "/" -> {
                if (firstNumber.isNotEmpty()) {
                    operator = value
                    isOperatorClicked = true
                }
            }

            "=" -> {
                if (firstNumber.isNotEmpty() && secondNumber.isNotEmpty()) {
                    val result = calculate(
                        firstNumber.toDouble(),
                        secondNumber.toDouble(),
                        operator
                    )
                    display.text = result.toString()
                    firstNumber = result.toString()
                    secondNumber = ""
                    isOperatorClicked = false
                }
            }

            else -> {
                if (!isOperatorClicked) {
                    firstNumber += value
                    display.text = firstNumber
                } else {
                    secondNumber += value
                    display.text = secondNumber
                }
            }
        }
    }

    private fun calculate(num1: Double, num2: Double, op: String): Double {
        return when (op) {
            "+" -> num1 + num2
            "-" -> num1 - num2
            "*" -> num1 * num2
            "/" -> if (num2 != 0.0) num1 / num2 else 0.0
            else -> 0.0
        }
    }
}