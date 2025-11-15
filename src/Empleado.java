/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Eliezer
 */

    public class Empleado {
    private int edad;
    private String departamento;

    public Empleado(int edad, String departamento) {
        this.edad = edad;
        this.departamento = departamento;
    }

    public int getEdad() {
        return edad;
    }

    public String getDepartamento() {
        return departamento;
    }

    public boolean esMayor() {
        return edad >= 18;
    }
}


