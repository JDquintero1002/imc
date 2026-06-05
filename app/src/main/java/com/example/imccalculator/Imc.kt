package com.example.imccalculator

data class Imc(
    val altura: Double,
    val peso: Double
) {
    fun calcularImc(): Double{
        return peso/(altura*altura)

    }
    fun diagnostico(): String{
        val res = calcularImc();
        return when{
            res<18.5 -> "desnutriciom"
            res in 18.5 .. 24.9 -> "peso ideal"
            res in 24.9 .. 29.9 -> "obesidad"
            else -> "Huesos anchos?"
        }
    }

}