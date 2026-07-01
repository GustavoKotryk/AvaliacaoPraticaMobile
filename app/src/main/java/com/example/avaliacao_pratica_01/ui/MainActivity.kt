package com.example.avaliacao_pratica_01.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.avaliacao_pratica_01.R
import com.example.avaliacao_pratica_01.databinding.ActivityMainBinding
import com.example.avaliacao_pratica_01.viewmodel.ProducaoViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private var inicioProducao: Long = 0L
    private var contadorPecas: Int = 0

    private val producaoViewModel = ProducaoViewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnRegistrarPeca.isEnabled = false
        binding.btnFinalizarProducao.isEnabled = false

        binding.btnIniciarProducao.setOnClickListener {
            iniciarProducao()
        }

        binding.btnRegistrarPeca.setOnClickListener {
            registrarPeca()
        }

        binding.btnFinalizarProducao.setOnClickListener {
            finalizarProducao()
        }
    }

    private fun iniciarProducao() {
        val linha = binding.edtLinha.text.toString()
        val operador = binding.edtOperador.text.toString()

        if (linha.isBlank() || operador.isBlank()) {
            Toast.makeText(this, R.string.erro_linha_operador, Toast.LENGTH_SHORT).show()
            return
        }

        inicioProducao = System.currentTimeMillis()
        contadorPecas = 0

        binding.txtContador.text = getString(R.string.contador_valor, contadorPecas)

        binding.edtLinha.isEnabled = false
        binding.edtOperador.isEnabled = false

        binding.btnIniciarProducao.isEnabled = false
        binding.btnRegistrarPeca.isEnabled = true
        binding.btnFinalizarProducao.isEnabled = true
    }

    private fun registrarPeca() {
        contadorPecas++
        binding.txtContador.text = getString(R.string.contador_valor, contadorPecas)
    }

    private fun finalizarProducao() {
        val fimProducao = System.currentTimeMillis()

        val tempoTotalMillis = fimProducao - inicioProducao
        val tempoTotalSegundos = tempoTotalMillis / 1000.0

        val taktTime = producaoViewModel.calcularTaktTime(
            tempoTotalSegundos,
            contadorPecas
        )

        val intent = Intent(this, RelatorioActivity::class.java)
        intent.putExtra("linha", binding.edtLinha.text.toString())
        intent.putExtra("operador", binding.edtOperador.text.toString())
        intent.putExtra("quantidadePecas", contadorPecas)
        intent.putExtra("tempoTotalSegundos", tempoTotalSegundos)
        intent.putExtra("taktTime", taktTime)

        startActivity(intent)
    }
}
