/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ej1;

/**
 *
 * @author delosrios
 */
public class Auto extends Vehiculo {
    private int cantidadPuertas;
    
    public Auto() {}
    
    public Auto(String marca){
        super(marca);
    }
    
    public Auto(String marca, String modelo) {
        super(marca, modelo);
    }
    
    public Auto(String marca, String modelo, int cantidadPuertas) {
        super(marca, modelo);
        this.cantidadPuertas = cantidadPuertas;
    }
        
    public int getCantidadPuertas() {
        return cantidadPuertas;
    }

    public void setCantidadPuertas(int cantidadPuertas) {
        this.cantidadPuertas = cantidadPuertas;
    }
    
    @Override
    public void mostrarInfo() {
        System.out.println("Marca: " + getMarca() +
                           ", modelo: " + getModelo() +
                           ", cantidadPuertas: " + getCantidadPuertas());
    }
    
}
