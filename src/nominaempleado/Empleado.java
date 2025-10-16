/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nominaempleado;

/**
 *
 * @author xavis
 */
public class Empleado {
    
    private String nombre;
    private String apellido;
    private double salarioMensual;
    
    /** Constructor con tres campos*/
    public Empleado(String nombre, String apellido, double salarioMensual) {
        setNombre(nombre);
        setApellido(apellido);
        setSalarioMensual(salarioMensual);
    }

    // Métodos getters y setters

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public double getSalarioMensual() {
        return salarioMensual;
    }

    // Método setter de validación para el salario si es negativo = 8500
    public void setSalarioMensual(double salarioMensual) {
        if (salarioMensual < 0) {
            this.salarioMensual = 8500.00;
        } else {
            this.salarioMensual = salarioMensual;
        }
    }
    
    //Método para mostrar la información del cliente
    public void mostrarInfo() {
        System.out.println("Empleado: " + nombre + " " + apellido);
        System.out.println("Salario mensual: $" + salarioMensual);
    }
    
}//cierra clase
