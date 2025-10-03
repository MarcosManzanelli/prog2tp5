/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package prog2tp5;

public class EditorVideo {
    public void exportar(String formato, Proyecto proyecto) {
        Render render = new Render(formato, proyecto);
        // Simulación del proceso de exportación:
        procesar(render);
        System.out.println("Exportación finalizada: " + render);
    }

    private void procesar(Render render) {
        // Lógica ficticia: validaciones, codificación, etc.
        if (render.getProyecto().getDuracionMin() > 240) {
            System.out.println("Advertencia: proyecto muy largo, esto puede tardar…");
        }
    }
}
