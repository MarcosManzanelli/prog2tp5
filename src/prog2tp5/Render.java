/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package prog2tp5;

import java.util.Objects;

public class Render {
    private final String formato;
    private final Proyecto proyecto;

    public Render(String formato, Proyecto proyecto) {
        if (formato == null || formato.isBlank()) throw new IllegalArgumentException("formato requerido");
        this.formato = formato.toUpperCase();
        this.proyecto = Objects.requireNonNull(proyecto, "proyecto requerido");
    }

    public String getFormato() { return formato; }
    public Proyecto getProyecto() { return proyecto; }

    @Override public String toString() {
        return "Render{formato='" + formato + "', proyecto=" + proyecto + "}";
    }
}
