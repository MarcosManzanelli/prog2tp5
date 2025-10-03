/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package prog2tp5;

public class GeneradorQR {
    public void generar(String valor, Usuario13 usuario13){
        CodigoQR qr = new CodigoQR(valor, usuario13);
        System.out.println("QR generado: " + qr);
    }
}
