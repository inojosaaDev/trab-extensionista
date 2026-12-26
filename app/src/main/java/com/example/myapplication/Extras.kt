package com.example.myapplication

/** Chaves usadas para passar dados entre as telas via Intent. */
object Extras {
    const val PRECO_LITRO = "PRECO_LITRO"
    const val CONSUMO_LITRO = "CONSUMO_LITRO"
    const val DISTANCIA = "DISTANCIA"
}

/** Converte texto digitado em Double aceitando vírgula ou ponto. Retorna null se inválido. */
fun String.toDoubleBR(): Double? = trim().replace(',', '.').toDoubleOrNull()
