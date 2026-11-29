/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adaptacioneimplementaciondecolas;
/**
 * Representa un nodo enlazado que almacena un dato genérico
 * y la referencia al siguiente nodo dentro de la cola.
 *
 * @author Oscar Abdiel 20251013
 */
public class Nodo<T> {

    private T dato;
    private Nodo<T> siguiente;

    /**
     * Construye un nodo con un dato y sin enlace posterior.
     *
     * @param dato Valor que almacenará el nodo.
     */
    public Nodo(T dato) {
        this(dato, null);
    }

    /**
     * Construye un nodo con un dato y su referencia al nodo siguiente.
     *
     * @param dato      Valor que almacenará el nodo.
     * @param siguiente Referencia al siguiente nodo en la fila.
     */
    public Nodo(T dato, Nodo<T> siguiente) {
        this.dato = dato;
        this.siguiente = siguiente;
    }

    /**
     * Obtiene el dato guardado en el nodo.
     *
     * @return El dato almacenado.
     */
    public T getDato() {
        return this.dato;
    }

    /**
     * Modifica el dato guardado en el nodo.
     *
     * @param dato Nuevo valor a asignar.
     */
    public void setDato(T dato) {
        this.dato = dato;
    }

    /**
     * Obtiene la referencia al siguiente nodo.
     *
     * @return El nodo siguiente, o {@code null} si es el último.
     */
    public Nodo<T> getSiguiente() {
        return this.siguiente;
    }

    /**
     * Establece la referencia al siguiente nodo.
     *
     * @param siguiente Nodo al que apuntará este nodo.
     */
    public void setSiguiente(Nodo<T> siguiente) {
        this.siguiente = siguiente;
    }
}