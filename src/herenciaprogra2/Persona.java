/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package herenciaprogra2;
 
/**
 *
 * @author gpopo
 */
public class Persona {
    protected String nombre;
    protected int edad;
    protected String dni;
 
    public Persona(String nombre, int edad, String dni) {
        this.nombre = nombre;
        this.edad = edad;
        this.dni = dni;
    }
 
    public void trabajar() {
        System.out.println(nombre + " esta trabajando.");
    }
    
@Override
public String toString() {
    return "Nombre: " + nombre + " | Edad: " + edad + " | DNI: " + dni;
}
}
