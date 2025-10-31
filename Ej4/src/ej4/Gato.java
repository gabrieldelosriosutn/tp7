/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ej4;

/**
 *
 * @author delosrios
 */
public class Gato extends Animal {
    
    @Override
    public void describirAnimal() {
        System.out.println("Es un gato!");
    }
    
    @Override
    public void hacerSonido() {
        System.out.println("Miau, miau!");
    }
}
