package com.example.myapplication

import android.os.Bundle
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import kotlin.math.abs

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        //Exercício 1
        val nome: String = "Bárbara"
        var idade = 21
        var peso = 155

        println("Nome: $nome, Idade: $idade, Peso: $peso")
        val textoprincipal: TextView = findViewById(R.id.textView)
        textoprincipal.text = "Nome: $nome, Idade: $idade, Peso: $peso"

        //Exercício 2
        var apelido: String? = "Babi"
        apelido = null
        val tamanho = apelido?.length
        println(tamanho)

        //Exercício 3
        val modelo: String = "Iphone 15"
        val marca: String = "Apple"
        var valor = 4000

        println("A marca do meu celular é: $marca")
        println("O modelo dele é: $modelo")
        println("Seu valor é de: $valor")

        //Exercício 4
        fun calc() {
            val limx = 2.0
            val delta = 0.000001
            val limDir = limx + delta
            val limEsquerda = limx - delta

        if(abs(x= limDir - limEsquerda) < 0.0001){
            println("O limite de f(x) quando tende a $limx é $limDir")
        } else {
            println("O limite não existe")
        }
            fun f(x: Double): Double {
                return (x * x - 16) / (x - 4)
            }
            fun exwhen (opcao: Int){
                when(opcao){
                    1 -> println("Você escolheu a opçao 1: Iniciar")
                    2 -> println("voce escolheu a opçao 2 : Configuraçoes")
                    3 -> println("voce escolheu a opçao 3: sair")
                    else -> println("opçao invalida")
                }
            }
        }


        //Exercicio 6

        class Aluno (val nome: String, var idade: Int){
            fun apresentar(){
                println("Ola, sou $nome, $idade anos")
            }
            fun aniversario(){
                idade++
                println("Parabéns, agora $idade anos")
            }
        }

    }

}





