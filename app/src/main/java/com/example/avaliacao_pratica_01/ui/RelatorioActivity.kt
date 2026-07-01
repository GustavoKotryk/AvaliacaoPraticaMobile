package com.example.avaliacao_pratica_01.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.avaliacao_pratica_01.R
import com.example.avaliacao_pratica_01.databinding.ActivityRelatorioBinding
import java.util.Locale

class RelatorioActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRelatorioBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityRelatorioBinding.inflate(layoutInflater)
        setContentView(binding.root)

        carregarRelatorio()

        binding.btnVoltar.setOnClickListener {
            finish()
        }
    }

    private fun carregarRelatorio() {
        val linha = intent.getStringExtra("linha") ?: ""
        val operador = intent.getStringExtra("operador") ?: ""
        val quantidadePecas = intent.getIntExtra("quantidadePecas", 0)
        val tempoTotalSegundos = intent.getDoubleExtra("tempoTotalSegundos", 0.0)
        val taktTime = intent.getDoubleExtra("taktTime", 0.0)

        val minutos = (tempoTotalSegundos / 60).toInt()
        val segundos = (tempoTotalSegundos % 60).toInt()

        binding.txtLinhaRelatorio.text = linha.uppercase(Locale.getDefault())
        binding.txtOperadorRelatorio.text = operador.uppercase(Locale.getDefault())
        binding.txtPecasRelatorio.text = getString(R.string.contador_valor, quantidadePecas)
        binding.txtTempoTotalRelatorio.text = getString(R.string.tempo_total_valor, minutos, segundos)
        binding.txtTaktTimeRelatorio.text = getString(R.string.takt_time_valor, taktTime)
    }
}
