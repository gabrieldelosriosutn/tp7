/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ej1;

/**
 *
 * @author delosrios
 */
public class Vehiculo {
    private String marca;
    private String modelo;
    
    public Vehiculo(){}
    
    public Vehiculo(String marca){
        this.marca = marca;
    }
    
    public Vehiculo(String marca, String modelo) {
        this(marca);
        this.modelo = modelo;
    }
    
    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    
    public void mostrarInfo() {
        System.out.println("Marca: " + marca +
                           ", modelo: " + modelo);
    }
}
