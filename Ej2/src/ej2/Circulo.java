/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ej2;

/**
 *
 * @author delosrios
 */
public class Circulo extends Figura {
    private double radio = 0;
    
    public Circulo(double radio) {
        this.radio = radio;
    }

    @Override
    void calcularArea() {        
        System.out.println(Math.pow(radio, 2) * Math.PI);
    }

    public double getRadio() {
        return radio;
    }

    public void setRadio(double radio) {
        this.radio = radio;
    }
    
}
