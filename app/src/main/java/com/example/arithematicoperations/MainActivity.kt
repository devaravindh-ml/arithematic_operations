package com.example.arithematicoperations. // Replace with your actual package name

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // Properties to hold references to our UI elements
    private lateinit var displayTextView: TextView

    // Variable to track the current input string
    private var currentInput: String = "0"

    // Flag to check if a result was just calculated
    private var lastWasOperator: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main) // Links to your XML layout

        // 1. Initialize the display TextView
        displayTextView = findViewById(R.id.text_display)
        updateDisplay()

        // 2. Find and assign listeners to all buttons (simplified for this example)
        setNumericOnClickListener()
        setOperatorOnClickListener()
        setClearAndEqualsListeners()
    }

    /** Updates the TextView with the current input string. */
    private fun updateDisplay() {
        displayTextView.text = currentInput
    }

    /** Sets up click listeners for all number (0-9) and decimal (.) buttons. */
    private fun setNumericOnClickListener() {
        val numericButtons = listOf(
            R.id.button_0, R.id.button_1, R.id.button_2, R.id.button_3,
            R.id.button_4, R.id.button_5, R.id.button_6, R.id.button_7,
            R.id.button_8, R.id.button_9, R.id.button_decimal
        )

        // **NOTE:** You must add IDs (e.g., android:id="@+id/button_1") to your XML buttons for this to work.

        for (id in numericButtons) {
            findViewById<Button>(id)?.setOnClickListener { view ->
                val buttonText = (view as Button).text.toString()

                if (currentInput == "0" && buttonText != ".") {
                    currentInput = buttonText
                } else if (buttonText == "." && currentInput.contains(".")) {
                    // Prevent multiple decimal points
                    return@setOnClickListener
                } else {
                    currentInput += buttonText
                }
                lastWasOperator = false
                updateDisplay()
            }
        }
    }

    /** Sets up click listeners for all operation (+, -, x, /) buttons. */
    private fun setOperatorOnClickListener() {
        val operatorButtons = listOf(
            R.id.button_add, R.id.button_subtract,
            R.id.button_multiply, R.id.button_divide
        )

        for (id in operatorButtons) {
            findViewById<Button>(id)?.setOnClickListener { view ->
                val operator = (view as Button).text.toString()

                // Prevent adding an operator right after another operator
                if (!lastWasOperator) {
                    // Append operator with spaces for easier parsing later
                    currentInput = "$currentInput $operator "
                    lastWasOperator = true
                    updateDisplay()
                }
            }
        }
    }

    /** Sets up listeners for Clear and Equals buttons. */
    private fun setClearAndEqualsListeners() {
        // Clear (C) button
        findViewById<Button>(R.id.button_clear)?.setOnClickListener {
            currentInput = "0"
            lastWasOperator = false
            updateDisplay()
        }

        // Equals (=) button
        findViewById<Button>(R.id.button_equals)?.setOnClickListener {
            // In a real calculator, you would call a function here to parse and evaluate 'currentInput'
            // For now, we'll just demonstrate the result is ready.
            currentInput = evaluateExpression(currentInput)
            lastWasOperator = true
            updateDisplay()
        }
    }

    /** Placeholder for the actual calculation logic. */
    private fun evaluateExpression(expression: String): String {
        // A complete evaluation requires handling order of operations (BODMAS/PEMDAS) and error checking.
        // For a simple arithmetic operation, we'll assume a basic left-to-right calculation for demonstration.

        return try {
            val parts = expression.trim().split(" ")
            if (parts.size < 3) return expression // Not a full equation yet

            var result = parts[0].toDouble()
            var i = 1
            while (i < parts.size - 1) {
                val operator = parts[i]
                val nextNumber = parts[i + 1].toDouble()

                when (operator) {
                    "+" -> result += nextNumber
                    "-" -> result -= nextNumber
                    "x" -> result *= nextNumber
                    "/" -> result /= nextNumber
                }
                i += 2
            }
            // Format to remove trailing .0 if it's an integer result
            if (result % 1.0 == 0.0) result.toLong().toString() else result.toString()

        } catch (e: Exception) {
            "Error"
        }
    }
}