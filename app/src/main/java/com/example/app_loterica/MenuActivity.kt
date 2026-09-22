package com.example.app_loterica

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MenuActivity : AppCompatActivity() {

    private lateinit var bttMega : Button
    private lateinit var bttMania : Button
    private lateinit var bttFacil : Button
    private lateinit var bttQuina : Button
    private lateinit var bttSair : Button


    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_menu)

        bttMega = findViewById(R.id.bttMega)
        bttMania = findViewById(R.id.bttMania)
        bttFacil = findViewById(R.id.bttFacil)
        bttQuina = findViewById(R.id.bttQuina)

        bttSair = findViewById(R.id.bttSair)


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        bttMega.setOnClickListener {
            val telaMega = Intent(this, MegaActivity::class.java)
            startActivity(telaMega)
            finish()
        }

        bttMania.setOnClickListener {
            val telaMania = Intent(this, ManiaActivity::class.java)
            startActivity(telaMania)
            finish()
        }

        bttFacil.setOnClickListener {
            val telaFacil = Intent(this, FacilActivity::class.java)
            startActivity(telaFacil)
            finish()
        }

        bttQuina.setOnClickListener {
            val telaQuina = Intent(this, FacilActivity::class.java)
            startActivity(telaQuina)
            finish()
        }

    }
}