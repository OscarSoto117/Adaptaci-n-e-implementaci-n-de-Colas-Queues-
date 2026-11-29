/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

package adaptacioneimplementaciondecolas;

import java.util.Scanner;

/**
 * Clase principal con menú interactivo para probar las operaciones
 * fundamentales de la estructura Cola.
 *
 * @author Oscar Abdiel 20251013
 */
public class AdaptacionEImplementacionDeColas {

    /**
     * Punto de entrada del programa de pruebas.
     *
     * @param args Argumentos de línea de comandos.
     */
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Cola<Integer> cola = new Cola<>();
        int opcion;

        do {
            System.out.println("\n===== MENÚ COLA (FIFO) =====");
            System.out.println("1. Encolar elemento (enqueue)");
            System.out.println("2. Desencolar elemento (dequeue)");
            System.out.println("3. Consultar frente (peek)");
            System.out.println("4. Verificar si está vacía (isEmpty)");
            System.out.println("5. Mostrar la cola");
            System.out.println("6. Ver tamaño");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = teclado.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Valor a encolar: ");
                    cola.enqueue(teclado.nextInt());
                    System.out.println("Elemento encolado correctamente.");
                    break;
                case 2:
                    try {
                        System.out.println("Elemento desencolado: " + cola.dequeue());
                    } catch (IllegalStateException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 3:
                    try {
                        System.out.println("Elemento al frente: " + cola.peek());
                    } catch (IllegalStateException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 4:
                    System.out.println(cola.isEmpty()
                            ? "La cola está vacía"
                            : "La cola contiene elementos");
                    break;
                case 5:
                    System.out.println(cola.toString());
                    break;
                case 6:
                    System.out.println("Tamaño: " + cola.getTamanio());
                    break;
                case 0:
                    System.out.println("Hasta luego");
                    break;
                default:
                    System.out.println("Opción inválida");
            }
        } while (opcion != 0);

        teclado.close();
    }
}