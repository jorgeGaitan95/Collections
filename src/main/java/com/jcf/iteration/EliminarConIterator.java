package com.jcf.iteration;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Clase que demuestra la solución segura para eliminar elementos durante la
 * iteración.
 * Usa Iterator.remove() que es la forma correcta de modificar una colección
 * mientras se itera.
 */
public class EliminarConIterator {
    public static void main(String[] args) {
        List<String> nombres = new ArrayList<>();
        nombres.add("Ana");
        nombres.add("Carlos");
        nombres.add("David");
        System.out.println("Lista original: " + nombres);

        // Usando Iterator para eliminar de forma segura
        Iterator<String> iterador = nombres.iterator();
        while (iterador.hasNext()) {
            String nombre = iterador.next();
            if (nombre.equals("Carlos")) {
                iterador.remove(); // Elimina de forma segura
            }
        }
        System.out.println("Lista después de eliminar: " + nombres);
    }
}
