package com.example.arithematicoperations

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var displayTextView: TextView

    private var currentInput: String="0"

    private var lastWasOperator: Boolean=false


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        displayTextView= findViewById(R.id.text_display)
        updateDisplay()

        setNumericOnClickListener()
        setOpratorOnClickListener()
        setClearAndEqualsListener()

        }
    private fun updateDisplay(){
        displayTextView.text = currentInput

    }
    private fun setNumericOnClickListener(){
        val numericButton = listOf(
            R.id.button_0, R.id.button_1,R.id.button_2,R.id.button_3,R.id.button_4,R.id.button_5,
            R.id.button_6,R.id.button_7,R.id.button_8,R.id.button_9,R.id.button_decimal
        )

    }
}