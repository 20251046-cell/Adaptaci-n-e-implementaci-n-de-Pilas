/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pilas;

/**
 *
 * @author hp
 */
public class Nodo {
    
    private int dato;
    private Nodo siguiente;

    /**
     * Constructor que inicializa el nodo con un valor y apunta a null.
     * 
     * @param dato Valor entero que almacenará el nodo.
     */
    public Nodo(int dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    /**
     * Obtiene el valor almacenado en el nodo.
     * 
     * @return El dato entero del nodo.
     */
    public int getDato() {
        return dato;
    }

    /**
     * Modifica el valor almacenado en el nodo.
     * 
     * @param dato Nuevo valor entero.
     */
    public void setDato(int dato) {
        this.dato = dato;
    }

    /**
     * Obtiene la referencia al siguiente nodo en la estructura.
     * 
     * @return El nodo siguiente, o null si es el último.
     */
    public Nodo getSiguiente() {
        return siguiente;
    }

    /**
     * Establece la referencia al siguiente nodo.
     * 
     * @param siguiente Nodo al que apuntará este nodo.
     */
    public void setSiguiente(Nodo siguiente) {
        this.siguiente = siguiente;
    }
}