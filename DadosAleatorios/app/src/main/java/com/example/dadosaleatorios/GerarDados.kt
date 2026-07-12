package com.example.dadosaleatorios;

import kotlin.random.Random

class GerarDados {
    fun gerarCpf(): String {
        val cpf = IntArray(11)

        for (i in 0 until 9) {
            cpf[i] = Random.nextInt(10)
        }

        var soma = 0
        for (i in 0 until 9) {
            soma += cpf[i] * (10 - i)
        }

        var resto = soma % 11
        cpf[9] = if (resto < 2) 0 else 11 - resto

        soma = 0
        for (i in 0 until 10) {
            soma += cpf[i] * (11 - i)
        }

        resto = soma % 11
        cpf[10] = if (resto < 2) 0 else 11 - resto

        return cpf.joinToString("")
    }

    fun gerarCNPJ(): String {
        val cnpj = IntArray(14)

        for (i in 0 until 12) {
            cnpj[i] = Random.nextInt(10)
        }

        val pesos1 = intArrayOf(5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2)
        var soma = 0
        for (i in 0 until 12) {
            soma += cnpj[i] * pesos1[i]
        }

        var resto = soma % 11
        cnpj[12] = if (resto < 2) 0 else 11 - resto

        val pesos2 = intArrayOf(6, 5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2)
        soma = 0
        for (i in 0 until 13) {
            soma += cnpj[i] * pesos2[i]
        }

        resto = soma % 11
        cnpj[13] = if (resto < 2) 0 else 11 - resto

        return cnpj.joinToString("")
    }

    fun gerarSenha(tamanho: String): String {
        val tamanhoInt = tamanho.toIntOrNull() ?: 8
        val caracteres =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZ" +
            "abcdefghijklmnopqrstuvwxyz" +
            "0123456789" +
            "!@#$%&*"

        return (1..tamanhoInt)
            .map { caracteres[Random.nextInt(caracteres.length)] }
            .joinToString("")
    }
}
