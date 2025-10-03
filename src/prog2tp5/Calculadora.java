/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package prog2tp5;

public class Calculadora {
    public void calcular(Impuesto impuesto){
        System.out.println();
        
        double base = impuesto.getMonto();
        double recargo = base * 0.05;
        double total = base + recargo;
        
        System.out.println("Contribuyente: " + impuesto.getContribuyente().getNombre()
                + " (CUIL " + impuesto.getContribuyente().getCuil() + ")");
        System.out.println("Base: " + base + " | Recargo(5%): " + recargo + " | Total: " + total);
        
    }
}   
