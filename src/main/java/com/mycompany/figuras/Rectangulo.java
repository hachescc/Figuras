/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.figuras;

/**
 *
 * @author user
 */
public class Rectangulo {
    private double base;
    private double altura;

    public Rectangulo(double base, double altura) {
        if (base <= 0 || altura <= 0) throw new IllegalArgumentException("Base y altura deben ser > 0");
        this.base = base;
        this.altura = altura;
    }

    public double area() { return base * altura; }
    public double perimetro() { return 2 * (base + altura); }
}


