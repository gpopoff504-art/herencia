/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package herenciaprogra2;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author gpopo
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        System.out.println("EMPLEADOS TECHCORP ");
        Desarrollador dev = new Desarrollador("Lebron James", 28, "0502-1998-02388", 35000, "Sistemas", "Java", 6);
        Gerente ger = new Gerente("Steph Curry", 42, "0512-1983-00591", 75000, "Gerencia", "Tecnologia", 12);
        DesarrolladorSenior senior = new DesarrolladorSenior("Michael Jordan", 35, "0512-1991-67420", 60000, "Sistemas", "Python", 20, 10, 8);
        Persona persona = new Persona("Yao Ming", 34, "0501-1992-89043");

        List<Empleado> empleados = new ArrayList<>();
        empleados.add(dev);
        empleados.add(ger);
        empleados.add(senior);

        for (Empleado e : empleados) {
            e.trabajar();
        }
        
        System.out.println(persona);
    }
}
