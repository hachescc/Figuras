/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.figuras;

/**
 *
 * @author user
 */
public class Cuadrado {
    private double lado;

    public Cuadrado(double lado) {
        if (lado <= 0) throw new IllegalArgumentException("El lado debe ser > 0");
        this.lado = lado;
    }

    public double area() { return lado * lado; }
    public double perimetro() { return 4 * lado; }
}

