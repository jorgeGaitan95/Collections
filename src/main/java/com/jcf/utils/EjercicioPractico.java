package com.jcf.utils;

import java.util.*;

/**
 * Clase que combina múltiples conceptos del Java Collection Framework.
 * Demuestra el uso de List, Set, Collections y operaciones combinadas.
 */
public class EjercicioPractico {
    public static void main(String[] args) {
        List<String> grupo1 = Arrays.asList("Ana", "Carlos", "Eduardo", "Beatriz");
        List<String> grupo2 = Arrays.asList("Diana", "Carlos", "Gabriel", "Ana");

        // 1. Combinar las listas.
        List<String> todos = new ArrayList<>(grupo1);
        todos.addAll(grupo2);
        System.out.println("1. Lista combinada: " + todos);

        // 2. Eliminar duplicados usando Set
        Set<String> conjuntoUnico = new HashSet<>(todos);
        List<String> listaSinDuplicados = new ArrayList<>(conjuntoUnico);
        System.out.println("2. Sin duplicados: " + listaSinDuplicados);

        // 3. Ordenar alfabéticamente
        Collections.sort(listaSinDuplicados);
        System.out.println("3. Ordenada alfabéticamente: " + listaSinDuplicados);

        // 4. Encontrar primero y último
        if (!listaSinDuplicados.isEmpty()) {
            String primero = listaSinDuplicados.get(0);
            String ultimo = listaSinDuplicados.get(listaSinDuplicados.size() - 1);
            System.out.println("4. Primer estudiante (alfabéticamente): " + primero);
            System.out.println("4. Último estudiante (alfabéticamente): " + ultimo);
        }
    }
}
