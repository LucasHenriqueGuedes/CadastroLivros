package com.example.cadastrolivros

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var editTextTitulo: EditText
    private lateinit var editTextAutor: EditText
    private lateinit var buttonCadastrar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inicializar os componentes
        editTextTitulo = findViewById(R.id.editTextTitulo)
        editTextAutor = findViewById(R.id.editTextAutor)
        buttonCadastrar = findViewById(R.id.buttonCadastrar)

        buttonCadastrar.setOnClickListener {
            val titulo = editTextTitulo.text.toString().trim()
            val autor = editTextAutor.text.toString().trim()

            // VALIDAÇÃO: Verificar se os campos estão vazios
            if (titulo.isEmpty() || autor.isEmpty()) {
                // Mostrar mensagem de erro
                Toast.makeText(
                    this,
                    "Por favor, preencha todos os campos!",
                    Toast.LENGTH_LONG
                ).show()

                if (titulo.isEmpty()) {
                    editTextTitulo.error = "Campo obrigatório"
                    editTextTitulo.requestFocus()
                }
                if (autor.isEmpty()) {
                    editTextAutor.error = "Campo obrigatório"
                    if (titulo.isNotEmpty()) {
                        editTextAutor.requestFocus()
                    }
                }
            } else {
                // Se passou na validação, prossegue para a próxima tela
                val intent = Intent(this, DetalhesLivroActivity::class.java)
                intent.putExtra("TITULO", titulo)
                intent.putExtra("AUTOR", autor)
                startActivity(intent)

                editTextTitulo.text.clear()
                editTextAutor.text.clear()
            }
        }
    }
}