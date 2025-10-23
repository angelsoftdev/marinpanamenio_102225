/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package marinpanamenio61025;

/**
 *
 * @author angel
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        ListaEnlazada lista = new ListaEnlazada();

        // Agregar nodos al inicio
        lista.agregarAlInicio(10);
        lista.agregarAlInicio(20);

        // Agregar nodos al final
        lista.agregarAlFinal(30);
        lista.agregarAlFinal(40);

        // Mostrar lista actual
        lista.mostrarLista();

        // Buscar valores
        lista.buscar(20);
        lista.buscar(50);

        // Eliminar valores
        lista.eliminar(20);
        lista.eliminar(50); // Intentar eliminar un valor que no existe

        // Mostrar lista final
        lista.mostrarLista();
    }
    
}
