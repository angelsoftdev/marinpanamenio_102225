/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package marinpanamenio102225;

import java.util.ArrayList;

/**
 *
 * @author angel
 */
public class Pila {

    private ArrayList<Integer> elementos; // Lista para almacenar los valores

    // Constructor
    public Pila() {
        elementos = new ArrayList<>();
    }

    // Método para agregar elementos
    public void push(int valor) {
        elementos.add(valor);
        System.out.println("Se agregó el valor: " + valor);
    }

    // Método para eliminar el último elemento agregado
    public Integer pop() {
        if (estaVacia()) {
            System.out.println("La pila está vacía, no se puede eliminar.");
            return null;
        }
        int valor = elementos.remove(elementos.size() - 1);
        System.out.println("Se eliminó el valor: " + valor);
        return valor;
    }

    // Método para ver el valor en la cima sin eliminarlo
    public Integer peek() {
        if (estaVacia()) {
            System.out.println("La pila está vacía, no hay elemento en la cima.");
            return null;
        }
        int valor = elementos.get(elementos.size() - 1);
        System.out.println("Valor en la cima: " + valor);
        return valor;
    }

    // Método para verificar si la pila está vacía
    public boolean estaVacia() {
        return elementos.isEmpty();
    }

    // Método para mostrar todos los elementos de la pila
    public void mostrarPila() {
        if (estaVacia()) {
            System.out.println("La pila está vacía.");
        } else {
            System.out.println("Contenido de la pila:");
            for (int i = elementos.size() - 1; i >= 0; i--) {
                System.out.println("| " + elementos.get(i) + " |");
            }
        }
    }
}
