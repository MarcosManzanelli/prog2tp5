/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package prog2tp5;

public class Autor {
    private String nombre, nacionalidad;

    public Autor(String nomrbre, String nacionalidad) {
        this.nombre = nomrbre;
        this.nacionalidad = nacionalidad;
    }

    @Override
    public String toString() {
        return "Autor{" + "nomrbre=" + nombre + ", nacionalidad=" + nacionalidad + '}';
    }
    
}
