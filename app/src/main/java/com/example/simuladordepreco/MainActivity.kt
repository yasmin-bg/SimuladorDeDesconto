package com.example.simuladordepreco

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val precoEditText = findViewById<EditText>(R.id.precoEditText)
        val descontoEditText = findViewById<EditText>(R.id.descontoEditText)
        val calcularButton = findViewById<Button>(R.id.calcularButton)
        val resultadoTextView = findViewById<TextView>(R.id.resultadoTextView)

        calcularButton.setOnClickListener {
            val preco = precoEditText.text.toString().toDoubleOrNull()
            val desconto = descontoEditText.text.toString().toDoubleOrNull()

            if (preco == null || desconto == null) {
                resultadoTextView.text = "Preencha todos os campos!"
                return@setOnClickListener
            }

            val precoFinal = preco * (1 - desconto / 100)
            resultadoTextView.text = "Preço com desconto: R$ %.2f".format(precoFinal)
        }
    }
}