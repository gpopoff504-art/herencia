/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package herenciaprogra2;

/**
 *
 * @author gpopo
 */
public class Desarrollador extends Empleado {

    private String lenguaje;
    private int proyectos;

    public Desarrollador(String nombre, int edad, String dni, double salario, String area, String lenguaje, int proyectos) {
        super(nombre, edad, dni, salario, area);
        this.lenguaje = lenguaje;
        this.proyectos = proyectos;
    }

    @Override
    public void trabajar() {
        System.out.println(nombre + " [Desarrollador] escribiendo codigo en " + lenguaje);
    }
}
