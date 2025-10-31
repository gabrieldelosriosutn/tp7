/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ej2;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author delosrios
 */
public class Ej2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        List<Figura> figuras = new ArrayList<>();
        figuras.add(new Circulo(6.00));
        figuras.add(new Rectangulo(6.00, 4.00));
        
        for(Figura figura : figuras) {
            figura.calcularArea();
        }
    }
    
}
