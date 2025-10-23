/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package marinpanamenio61025;

/**
 *
 * @author angel
 */
public class ListaEnlazada {
    private Nodo cabeza; // Primer nodo de la lista

    public ListaEnlazada() {
        cabeza = null;
    }

    // Agregar un nodo al principio
    public void agregarAlInicio(int valor) {
        Nodo nuevo = new Nodo(valor);
        nuevo.siguiente = cabeza;
        cabeza = nuevo;
        System.out.println("Se agregó al inicio: " + valor);
    }

    // Agregar un nodo al final
    public void agregarAlFinal(int valor) {
        Nodo nuevo = new Nodo(valor);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
        System.out.println("Se agregó al final: " + valor);
    }

    // Eliminar un nodo por valor
    public void eliminar(int valor) {
        if (cabeza == null) {
            System.out.println("Lista vacía, no se puede eliminar.");
            return;
        }

        if (cabeza.valor == valor) {
            cabeza = cabeza.siguiente;
            System.out.println("Se eliminó el valor: " + valor);
            return;
        }

        Nodo actual = cabeza;
        while (actual.siguiente != null && actual.siguiente.valor != valor) {
            actual = actual.siguiente;
        }

        if (actual.siguiente == null) {
            System.out.println("Valor no encontrado: " + valor);
        } else {
            actual.siguiente = actual.siguiente.siguiente;
            System.out.println("Se eliminó el valor: " + valor);
        }
    }

    // Mostrar toda la lista
    public void mostrarLista() {
        if (cabeza == null) {
            System.out.println("La lista está vacía.");
            return;
        }

        System.out.print("Lista: ");
        Nodo actual = cabeza;
        while (actual != null) {
            System.out.print(actual.valor + " -> ");
            actual = actual.siguiente;
        }
        System.out.println("null");
    }

    // Consultar si un valor existe en la lista
    public boolean buscar(int valor) {
        Nodo actual = cabeza;
        while (actual != null) {
            if (actual.valor == valor) {
                System.out.println("Valor encontrado: " + valor);
                return true;
            }
            actual = actual.siguiente;
        }
        System.out.println("Valor no encontrado: " + valor);
        return false;
    }
}
