/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ej3;

/**
 *
 * @author delosrios
 */
public class EmpleadoPlanta extends Empleado {
    
    
    public EmpleadoPlanta(double sueldo) {
        super(sueldo);
    }
    
    @Override
    public double calcularSueldo() {
       return getSueldo() * 1.1;
    }
}
