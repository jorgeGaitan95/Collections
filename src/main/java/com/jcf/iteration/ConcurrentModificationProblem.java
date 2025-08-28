package com.jcf.iteration;

import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;

/**
 * Clase que demuestra el problema de ConcurrentModificationException.
 * Muestra qué NO se debe hacer al iterar y modificar una colección
 * simultáneamente.
 */
public class ConcurrentModificationProblem {
    public static void main(String[] args) {
        List<String> nombres = new ArrayList<>();
        nombres.add("Ana");
        nombres.add("Carlos");
        nombres.add("David");
        nombres.add("Elena");
        nombres.add("Fernando");

        System.out.println("Lista original: " + nombres);
        System.out.println("Intentando eliminar a 'Carlos' con un for-each...");

        try {
            // ¡PELIGRO! Esto lanzará ConcurrentModificationException
            Iterator<String> iterator = nombres.iterator();
            while (iterator.hasNext()) {
                String nombre = iterator.next();
                if (nombre.equals("Carlos")) {
                    nombres.remove(nombre); // No se puede modificar la lista mientras se itera así
                }
            }
        } catch (java.util.ConcurrentModificationException e) {
            System.out.println("ERROR: Se ha producido la excepción esperada: " + e);
        }
    }
}
