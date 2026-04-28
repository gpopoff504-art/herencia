/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package herenciaprogra2;
 
/**
 *
 * @author gpopo
 */
public class Gerente extends Empleado {
    private String departamento;
    private int equipo;
 
    public Gerente(String nombre, int edad, String dni, double salario, String area, String departamento, int equipo) {
        super(nombre, edad, dni, salario, area);
        this.departamento = departamento;
        this.equipo = equipo;
    }
 
    @Override
    public void trabajar() {
        System.out.println(nombre + " [Gerente] coordinando " + equipo + " personas en " + departamento);
    }
}

