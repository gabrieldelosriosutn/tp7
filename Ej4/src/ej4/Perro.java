/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ej4;

/**
 *
 * @author delosrios
 */
public class Perro extends Animal {
    
    @Override
    public void describirAnimal() {
        System.out.println("Es un perro!");
    }
    
    @Override
    public void hacerSonido() {
        System.out.println("Guau, guau!");
    }
}
