/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adaptacioneimplementaciondecolas;
/**
 * Implementación dinámica de la estructura de datos lineal Cola (FIFO)
 * mediante nodos enlazados con referencias al frente y al final.
 *
 * @author Oscar Abdiel 20251013
 */
public class Cola<T> {

    private Nodo<T> frente;
    private Nodo<T> fin;
    private int tamanio;

    /**
     * Inicializa una cola vacía.
     */
    public Cola() {
        this.frente = null;
        this.fin = null;
        this.tamanio = 0;
    }

    /**
     * Inserta un nuevo elemento al final de la cola (enqueue).
     *
     * @param valor Dato a encolar.
     */
    public void enqueue(T valor) {
        Nodo<T> nuevo = new Nodo<>(valor);
        if (isEmpty()) {
            this.frente = nuevo;
        } else {
            this.fin.setSiguiente(nuevo);
        }
        this.fin = nuevo;
        this.tamanio++;
    }

    /**
     * Retira y devuelve el elemento ubicado al frente de la cola (dequeue).
     *
     * @return El dato retirado del frente.
     * @throws IllegalStateException Si la cola se encuentra vacía.
     */
    public T dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("La cola está vacía, no se puede desencolar.");
        }
        T valorFrente = this.frente.getDato();
        this.frente = this.frente.getSiguiente();
        if (this.frente == null) {
            this.fin = null;
        }
        this.tamanio--;
        return valorFrente;
    }

    /**
     * Consulta el elemento ubicado al frente sin retirarlo de la cola (peek).
     *
     * @return El dato actual en el frente.
     * @throws IllegalStateException Si la cola se encuentra vacía.
     */
    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("La cola está vacía, no hay elementos al frente.");
        }
        return this.frente.getDato();
    }

    /**
     * Verifica si la cola no contiene elementos.
     *
     * @return {@code true} si está vacía; {@code false} en caso contrario.
     */
    public boolean isEmpty() {
        return this.frente == null;
    }

    /**
     * Devuelve la cantidad actual de elementos en la cola.
     *
     * @return Número de elementos encolados.
     */
    public int getTamanio() {
        return this.tamanio;
    }

    /**
     * Construye una representación en texto del contenido de la cola
     * desde el frente hasta el final.
     *
     * @return Cadena con los elementos de la cola.
     */
    @Override
    public String toString() {
        if (isEmpty()) {
            return "Cola vacía";
        }
        StringBuilder sb = new StringBuilder("Frente -> ");
        Nodo<T> actual = this.frente;
        while (actual != null) {
            sb.append("[").append(actual.getDato()).append("]");
            if (actual.getSiguiente() != null) {
                sb.append(" -> ");
            }
            actual = actual.getSiguiente();
        }
        sb.append(" <- Fin");
        return sb.toString();
    }
}