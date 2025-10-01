/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.figuras;

/**
 *
 * @author user
 */
public class TrianguloRectangulo {
    private double cateto1;
    private double cateto2;

    public TrianguloRectangulo(double cateto1, double cateto2) {
        if (cateto1 <= 0 || cateto2 <= 0) throw new IllegalArgumentException("Los catetos deben ser > 0");
        this.cateto1 = cateto1;
        this.cateto2 = cateto2;
    }

    public double hipotenusa() { return Math.sqrt(cateto1*cateto1 + cateto2*cateto2); }
    public double area() { return (cateto1 * cateto2) / 2.0; }
    public double perimetro() { return cateto1 + cateto2 + hipotenusa(); }

    public String tipo() { return (Double.compare(cateto1, cateto2) == 0) ? "Isósceles" : "Escaleno"; }
}
