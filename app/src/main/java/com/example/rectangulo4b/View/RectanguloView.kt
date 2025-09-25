package com.example.rectangulo4b.View

import com.example.rectangulo4b.Contract.RectanguloContract

class RectanguloView : RectanguloContract.RectanguloView {

    private lateinit var presenter: RectanguloContract.RectanguloPresenter

    fun setPresenter(presentador: RectanguloContract.RectanguloPresenter) {
        presenter = presentador
    }

    fun inicio() {
        println("--- Calculadora de Rectángulo ---")
        println("Captura la Base...")
        val b = readln().toFloat()
        println("Captura la Altura...")
        val h = readln().toFloat()

        println("... Menú de opciones ...")
        println("[1] Calcular Area")
        println("[2] Calcular Perímetro")
        println("[3] Calcular Tipo de Rectangulo")
        println("[4] Salir")
        val op = readln()

        when (op) {
            "1" -> presenter.CalcularArea(b, h)
            "2" -> presenter.CalcularPerimetro(b, h)
            "3" -> presenter.CalcularTipoRectangulo(b, h)
            "4" -> return
            else -> println("Opcion invalida")
        }
    }

    override fun ShowArea(area: Float) {
        println("El área del rectángulo es: ${area} m²")
    }

    override fun ShowPerimetro(perimetro: Float) {
        println("El perímetro del rectángulo es: $perimetro m")
    }

    override fun ShowTipoRectangulo(tipo: String) {
        println("El tipo de rectángulo es: $tipo")
    }

    override fun ShowError() {
        println("Error: La base y altura deben ser mayores que cero")
    }
}