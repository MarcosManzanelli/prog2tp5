/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package prog2tp5;

public class CodigoQR {
    private String valor;
    private Usuario13 usuario13;

    public CodigoQR(String valor, Usuario13 usuario13) {
        this.valor = valor;
        this.usuario13 = usuario13;
    }

    public String getValor() {
        return valor;
    }

    public Usuario13 getUsuario13() {
        return usuario13;
    }

    @Override
    public String toString() {
        return "CodigoQR{" + "valor=" + valor + ", usuario13=" + usuario13 + '}';
    }
    
    
}
