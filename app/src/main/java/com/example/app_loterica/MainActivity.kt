package com.example.app_loterica

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private lateinit var txtQtdNumeros : EditText
    private lateinit var txtQtdJogos : EditText

    private lateinit var bttSortear : Button

    private lateinit var lbMensagem : TextView
    private lateinit var txtNumerosGerados : TextView

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        txtQtdNumeros = findViewById(R.id.txtQtdNumeros)
        txtQtdJogos = findViewById(R.id.txtQtdJogos)
        txtNumerosGerados = findViewById(R.id.txtNumerosGerados)

        bttSortear = findViewById(R.id.bttSortear)

        lbMensagem = findViewById(R.id.lbMensagem)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        bttSortear.setOnClickListener {
            sortearNumeros()
        }
    }

    fun sortearNumeros(){
        var qtdNumeros = txtQtdNumeros.text.toString().toInt();
        var qtdJogos = txtQtdJogos.text.toString().toInt();
        var listaGeral = mutableListOf<String>();
        var numerosGerados = mutableListOf<Int>();
        var numero : Int;

        if(qtdNumeros !in 6 .. 20){
            lbMensagem.text = "Insira uma quantidade de numeros maior a 0 e menor a 20";
            return
        }

        for (i in 1 .. qtdJogos step 1) {
            for (j in 0 until qtdNumeros step 1) {
                numero = Random.nextInt(0, 100);

                if (!numerosGerados.contains(numero)) {
                    numerosGerados.add(numero);
                }
            }
            listaGeral.add("Jogo ${i}: ${numerosGerados.sorted()}")
            numerosGerados.clear()
        }

        txtNumerosGerados.text = listaGeral.joinToString("\n")
    }


}