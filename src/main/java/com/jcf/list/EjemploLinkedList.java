package com.jcf.list;

import java.util.LinkedList;

/**
 * Clase que demuestra el uso de LinkedList en Java.
 * Muestra las operaciones específicas de LinkedList como addFirst, addLast,
 * etc.
 */
public class EjemploLinkedList {
    public static void main(String[] args) {
        // LinkedList como lista
        LinkedList<String> nombres = new LinkedList<>();

        // Operaciones específicas de LinkedList
        nombres.add("Ana"); // Añadir al final
        nombres.addFirst("María"); // Añadir al inicio (eficiente)
        nombres.addLast("Pedro"); // Añadir al final (explícito)
        System.out.println("LinkedList después de añadir: " + nombres);

        // Recuperar elementos de posiciones específicas
        System.out.println("Primero: " + nombres.getFirst());
        System.out.println("Último: " + nombres.getLast());

        // Eliminar elementos (operaciones eficientes)
        nombres.removeFirst();
        nombres.removeLast();
        System.out.println("Después de eliminar extremos: " + nombres);
    }
}
