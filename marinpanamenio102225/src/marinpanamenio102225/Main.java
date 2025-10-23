/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package marinpanamenio102225;

/**
 *
 * @author angel
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Crear objeto de la clase Pila
        Pila pila = new Pila();

        // Agregar elementos a la pila
        pila.push(5);
        pila.push(10);
        pila.push(15);

        // Mostrar pila actual
        pila.mostrarPila();

        // Mostrar el valor en la cima
        pila.peek();

        // Eliminar un elemento
        pila.pop();

        // Mostrar pila después de eliminar
        pila.mostrarPila();

        // Verificar si la pila está vacía
        System.out.println("¿La pila está vacía? " + pila.estaVacia());

        // Vaciar completamente la pila
        pila.pop();
        pila.pop();
        pila.pop(); // Intentar eliminar cuando ya está vacía

        // Verificar estado final
        System.out.println("¿La pila está vacía? " + pila.estaVacia());
    }
}
