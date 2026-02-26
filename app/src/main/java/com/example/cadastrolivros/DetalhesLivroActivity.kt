package com.example.cadastrolivros

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetalhesLivroActivity : AppCompatActivity() {

    private lateinit var textViewTitulo: TextView
    private lateinit var textViewAutor: TextView
    private lateinit var buttonVoltar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalhes_livro)

        // Inicializar os componentes
        textViewTitulo = findViewById(R.id.textViewTitulo)
        textViewAutor = findViewById(R.id.textViewAutor)
        buttonVoltar = findViewById(R.id.buttonVoltar)

        // Receber os dados da MainActivity
        val titulo = intent.getStringExtra("TITULO") ?: "Título não informado"
        val autor = intent.getStringExtra("AUTOR") ?: "Autor não informado"

        // Exibir os dados
        textViewTitulo.text = "Título: $titulo"
        textViewAutor.text = "Autor: $autor"

        // Configurar botão voltar
        buttonVoltar.setOnClickListener {
            finish()
        }
    }
}