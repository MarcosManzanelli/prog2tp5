/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package prog2tp5;

public class Documento {
    private String titulo, contenido;
    private FirmaDigital firmaDigital;
    private Usuario8 usuario;

    public Documento(String titulo, String contenido, String codigoHash, String fecha, Usuario8 usuario) {
        this.titulo = titulo;
        this.contenido = contenido;
        this.firmaDigital = new FirmaDigital(codigoHash, fecha, usuario);
    }

    @Override
    public String toString() {
        return "Documento{" + "titulo=" + titulo + ", contenido=" + contenido + ", firmaDigital=" + firmaDigital +'}';
    }
    
    
}
