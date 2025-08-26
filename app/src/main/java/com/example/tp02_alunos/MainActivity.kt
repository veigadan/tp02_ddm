package com.example.tp02_alunos

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etNomeAluno = findViewById<EditText>(R.id.etNomeAluno)
        val btnProximaTela = findViewById<Button>(R.id.btnProximaTela)

        btnProximaTela.setOnClickListener {
            val nomeAluno = etNomeAluno.text.toString()

            if (nomeAluno.isNotBlank()) {
                val intent = Intent(this, AlunoActivity::class.java)

                intent.putExtra("EXTRA_NOME_ALUNO", nomeAluno)

                startActivity(intent)
            } else {
                Toast.makeText(this, "Por favor, digite o nome do aluno.", Toast.LENGTH_SHORT).show()
            }
        }
    }
}