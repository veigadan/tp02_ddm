package com.example.tp02_alunos

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import kotlin.random.Random

class AlunoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_aluno)

        val tvNomeAlunoExibicao = findViewById<TextView>(R.id.tvNomeAlunoExibicao)
        val btnGerarMatricula = findViewById<Button>(R.id.btnGerarMatricula)
        val tvNumeroMatricula = findViewById<TextView>(R.id.tvNumeroMatricula)

        val nomeAluno = intent.getStringExtra("EXTRA_NOME_ALUNO")

        tvNomeAlunoExibicao.text = nomeAluno

        btnGerarMatricula.setOnClickListener {
            val numeroMatricula = Random.nextInt(100000, 999999)

            tvNumeroMatricula.text = numeroMatricula.toString()
        }
    }
}