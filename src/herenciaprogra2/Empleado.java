/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package herenciaprogra2;
 
/**
 *
 * @author gpopo
 */
public class Empleado extends Persona {
    protected double salario;
    protected String area;
 
    public Empleado(String nombre, int edad, String dni, double salario, String area) {
        super(nombre, edad, dni);
        this.salario = salario;
        this.area = area;
    }
 
    @Override
    public void trabajar() {
        System.out.println(nombre + " [Empleado] trabajando en " + area);
    }
}
