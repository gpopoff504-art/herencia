/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package herenciaprogra2;
 
/**
 *
 * @author gpopo
 */
public class DesarrolladorSenior extends Desarrollador {
    private int experiencia;
    private int proyectosLiderados;
 
    public DesarrolladorSenior(String nombre, int edad, String dni, double salario, String area, String lenguaje, int proyectos, int experiencia, int proyectosLiderados) {
        super(nombre, edad, dni, salario, area, lenguaje, proyectos);
        this.experiencia = experiencia;
        this.proyectosLiderados = proyectosLiderados;
    }
 
    @Override
    public void trabajar() {
        System.out.println(nombre + " [Senior] liderando equipo con " + experiencia + " años de experiencia");
    }
}
