package com.example.avaliacao_pratica_01.model

data class Producao(
    val linha: String,
    val operador: String,
    val quantidadePecas: Int,
    val tempoTotalSegundos: Double,
    val taktTime: Double
)