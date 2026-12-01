/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pilas;

/**
 *
 * @author hp
 */
public class Pila {
    
    private Nodo cima;
    private int tamanio;

    /**
     * Constructor por defecto. Inicializa una pila vacía.
     */
    public Pila() {
        this.cima = null;
        this.tamanio = 0;
    }

    /**
     * Verifica si la pila no contiene elementos.
     * 
     * @return true si la pila está vacía, false en caso contrario.
     */
    public boolean estaVacia() {
        return cima == null;
    }

    /**
     * Devuelve la cantidad de elementos almacenados en la pila.
     * 
     * @return Número entero con el tamaño actual de la pila.
     */
    public int getTamanio() {
        return tamanio;
    }

    /**
     * Inserta un nuevo elemento en la cima de la pila (operación push).
     * 
     * @param dato Valor entero a apilar.
     */
    public void push(int dato) {
        Nodo nuevoNodo = new Nodo(dato);
        nuevoNodo.setSiguiente(cima);
        cima = nuevoNodo;
        tamanio++;
    }

    /**
     * Elimina y devuelve el elemento ubicado en la cima de la pila (operación pop).
     * 
     * @return El valor entero que estaba en la cima.
     * @throws IllegalStateException Si se intenta extraer de una pila vacía.
     */
    public int pop() {
        if (estaVacia()) {
            throw new IllegalStateException("Error: Subdesbordamiento (Underflow). La pila está vacía.");
        }
        int datoExtraido = cima.getDato();
        cima = cima.getSiguiente();
        tamanio--;
        return datoExtraido;
    }

    /**
     * Consulta el elemento ubicado en la cima sin eliminarlo (operación peek).
     * 
     * @return El valor entero en la cima de la pila.
     * @throws IllegalStateException Si la pila está vacía.
     */
    public int peek() {
        if (estaVacia()) {
            throw new IllegalStateException("Error: La pila está vacía, no hay elementos en la cima.");
        }
        return cima.getDato();
    }

    /**
     * Muestra en consola todos los elementos de la pila desde la cima hasta el fondo.
     */
    public void mostrarPila() {
        if (estaVacia()) {
            System.out.println("[ Pila vacía ]");
            return;
        }
        Nodo actual = cima;
        System.out.println("--- Cima ---");
        while (actual != null) {
            System.out.println("  [ " + actual.getDato() + " ]");
            actual = actual.getSiguiente();
        }
        System.out.println("--- Base ---");
    }
}
