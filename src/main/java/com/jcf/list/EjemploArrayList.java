package com.jcf.list;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase que demuestra el uso completo de ArrayList en Java.
 * Muestra las operaciones básicas como añadir, acceder, modificar y eliminar
 * elementos.
 */
public class EjemploArrayList {
    public static void main(String[] args) {
        // Crear una lista de estudiantes
        List<String> estudiantes = new ArrayList<>();

        // Añadir estudiantes
        estudiantes.add("María");
        estudiantes.add("Juan");
        estudiantes.add("Carlos");
        estudiantes.add("María"); // Se permite duplicado
        System.out.println("Lista inicial: " + estudiantes);

        // Acceder por índice
        System.out.println("Primer estudiante: " + estudiantes.get(0));

        // Modificar un elemento
        estudiantes.set(1, "Juan Carlos");
        System.out.println("Lista después de modificar: " + estudiantes);

        // Eliminar un elemento
        estudiantes.remove(2);
        System.out.println("Lista después de eliminar: " + estudiantes);

        // Recorrer la lista
        System.out.println("Recorriendo la lista:");
        for (String estudiante : estudiantes) {
            System.out.println("- " + estudiante);
        }
    }
}
