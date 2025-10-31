/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ej3;

/**
 *
 * @author delosrios
 */
public abstract class Empleado {
    private double sueldo;
    
    public Empleado(double sueldo) {
        this.sueldo = sueldo;
    }
    
    public double calcularSueldo() {
        return this.sueldo;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }
    
    
}
