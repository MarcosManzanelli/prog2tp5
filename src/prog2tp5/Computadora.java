/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package prog2tp5;

public class Computadora {
    private String marca, numeroSerie;
    private PlacaMadre placamadre;
    private Propietario propietario;

    public Computadora(String marca, String numeroSerie, PlacaMadre placamadre) {
        this.marca = marca;
        this.numeroSerie = numeroSerie;
        this.placamadre = placamadre;
    }

    public void setPropietario(Propietario propietario) {
        this.propietario = propietario;
    }

    @Override
    public String toString() {
        return "Computadora{" + "marca=" + marca + ", numeroSerie=" + numeroSerie + ", placamadre=" + placamadre + '}';
    }
    
    
    
}
