/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ej3;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author delosrios
 */
public class Ej3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        List<Empleado> empleados = new ArrayList<>();
        
        EmpleadoTemporal empleado1 = new EmpleadoTemporal(800);
        EmpleadoPlanta empleado2 = new EmpleadoPlanta(1100);
        empleados.add(empleado1);
        empleados.add(empleado2);
        
        for(Empleado empleado : empleados){
            if(empleado instanceof EmpleadoTemporal) {
                System.out.println("Empleado Temporal");
            } else if (empleado instanceof EmpleadoPlanta) {
                System.out.println("Empleado Planta");
            }
            System.out.println("Sueldo: " + empleado.calcularSueldo());
        }
    }
    
}
