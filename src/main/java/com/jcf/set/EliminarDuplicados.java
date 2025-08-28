package com.jcf.set;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Clase que demuestra cómo eliminar duplicados de una lista usando Set.
 * Muestra la utilidad de HashSet para mantener elementos únicos.
 */
public class EliminarDuplicados {
    public static void main(String[] args) {
        // Lista original con duplicados
        List<String> listaDuplicados = new ArrayList<>();
        listaDuplicados.add("Manzana");
        listaDuplicados.add("Pera");
        listaDuplicados.add("Manzana"); // Duplicado
        listaDuplicados.add("Naranja");
        listaDuplicados.add("Pera"); // Duplicado
        System.out.println("Lista original: " + listaDuplicados);

        // Eliminar duplicados usando un Set
        Set<String> sinDuplicados = new HashSet<>(listaDuplicados);

        // Convertir de nuevo a lista si es necesario
        List<String> listaSinDuplicados = new ArrayList<>(sinDuplicados);
        System.out.println("Lista sin duplicados (el orden puede no conservarse): " + listaSinDuplicados);
    }
}
