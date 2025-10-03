/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package prog2tp5;

public class Conductor {
    private String nombre, licencia;
    private Vehiculo vehiculo;

    public Conductor(String nombre, String licencia, Vehiculo vehiculo) {
        this.nombre = nombre;
        this.licencia = licencia;
        this.vehiculo = vehiculo;
    }

    @Override
    public String toString() {
        return "Conductor{" + "nombre=" + nombre + ", licencia=" + licencia + ", vehiculo=" + vehiculo + '}';
    }
    
    
}
