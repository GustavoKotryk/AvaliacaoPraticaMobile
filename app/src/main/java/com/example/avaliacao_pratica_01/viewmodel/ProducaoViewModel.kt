package com.example.avaliacao_pratica_01.viewmodel

class ProducaoViewModel {

    fun calcularTaktTime(tempoTotalSegundos: Double, quantidadePecas: Int): Double {
        if (quantidadePecas <= 0) {
            return 0.0
        }

        return tempoTotalSegundos / quantidadePecas
    }
}