/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.figuras;

/**
 *
 * @author user
 */
import javax.swing.JOptionPane;

public class Figuras {

    public static void main(String[] args) {
        int opcion;
        do {
            opcion = pedirEntero(
                "--- MENÚ FIGURAS ---\n" +
                "1. Círculo (área y perímetro)\n" +
                "2. Rectángulo (área y perímetro)\n" +
                "3. Cuadrado (área y perímetro)\n" +
                "4. Triángulo rectángulo (área, hipotenusa, perímetro, tipo)\n" +
                "5. Salir\n\n" +
                "Elija una opción :"
            );

            try {
                switch (opcion) {
                    case 1 -> calcularCirculo();
                    case 2 -> calcularRectangulo();
                    case 3 -> calcularCuadrado();
                    case 4 -> calcularTrianguloRectangulo();
                    case 5 -> JOptionPane.showMessageDialog(null, "Saliendo... ¡Gracias!");
                    default -> JOptionPane.showMessageDialog(null, "Opción inválida.");
                }
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(null, "Dato inválido: " + ex.getMessage());
            }

        } while (opcion != 5);
    }


    private static void calcularCirculo() {
        double r = pedirDouble("Ingrese el radio (> 0):");
        Circulo c = new Circulo(r);
        JOptionPane.showMessageDialog(null,
            String.format("CÍRCULO%nÁrea = %.2f%nPerímetro = %.2f", c.area(), c.perimetro()));
    }

    private static void calcularRectangulo() {
        double b = pedirDouble("Ingrese la base (> 0):");
        double h = pedirDouble("Ingrese la altura (> 0):");
        Rectangulo r = new Rectangulo(b, h);
        JOptionPane.showMessageDialog(null,
            String.format("RECTÁNGULO%nÁrea = %.2f%nPerímetro = %.2f", r.area(), r.perimetro()));
    }

    private static void calcularCuadrado() {
        double l = pedirDouble("Ingrese el lado (> 0):");
        Cuadrado q = new Cuadrado(l);
        JOptionPane.showMessageDialog(null,
            String.format("CUADRADO%nÁrea = %.2f%nPerímetro = %.2f", q.area(), q.perimetro()));
    }

    private static void calcularTrianguloRectangulo() {
        double c1 = pedirDouble("Ingrese el cateto 1 (> 0):");
        double c2 = pedirDouble("Ingrese el cateto 2 (> 0):");
        TrianguloRectangulo t = new TrianguloRectangulo(c1, c2);
        JOptionPane.showMessageDialog(null,
            String.format(
                "TRIÁNGULO RECTÁNGULO%nÁrea = %.2f%nHipotenusa = %.2f%nPerímetro = %.2f%nTipo = %s",
                t.area(), t.hipotenusa(), t.perimetro(), t.tipo()
            )
        );
    }


    private static int pedirEntero(String mensaje) {
        while (true) {
            String s = JOptionPane.showInputDialog(mensaje);
            if (s == null) return 5; 
            try {
                return Integer.parseInt(s.trim());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Ingrese un número entero válido.");
            }
        }
    }

    private static double pedirDouble(String mensaje) {
        while (true) {
            String s = JOptionPane.showInputDialog(mensaje);
            if (s == null) throw new IllegalArgumentException("Operación cancelada");
            try {
                double v = Double.parseDouble(s.trim());
                if (v <= 0) throw new NumberFormatException();
                return v;
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Ingrese un número > 0 válido.");
            }
        }
    }
}
