/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.figuras;

/**
 *
 * @author user
 */
public class Circulo {
    private double radio;

    public Circulo(double radio) {
        if (radio <= 0) throw new IllegalArgumentException("El radio debe ser > 0");
        this.radio = radio;
    }

    public double area() { return Math.PI * radio * radio; }
    public double perimetro() { return 2 * Math.PI * radio; }
}
