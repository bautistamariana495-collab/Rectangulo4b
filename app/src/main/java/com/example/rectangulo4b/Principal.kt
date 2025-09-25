package com.example.rectangulo4b

import com.example.rectangulo4b.Presenter.RectanguloPresenter
import com.example.rectangulo4b.View.RectanguloView

fun main(){
    var objeto= RectanguloView()
    var presentador= RectanguloPresenter(objeto)
    objeto.setPresenter(presentador)
    println("Punto de entrada...")
    objeto.inicio()
}