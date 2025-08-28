package com.jcf.foundations;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase que demuestra la importancia de los Generics en Java.
 * Compara el uso de colecciones sin generics (peligroso) vs con generics
 * (seguro).
 */
public class GenericsDemo {
    public static void main(String[] args) {
        // --- Parte 1: Sin Generics (Peligroso) ---
        System.out.println("--- DEMO SIN GENERICS ---");
        List listaNoSegura = new ArrayList();
        listaNoSegura.add("Juan");
        listaNoSegura.add(123); // Permite añadir cualquier tipo de objeto

        try {
            // Al recuperar, necesitamos hacer un cast explícito
            String nombre = (String) listaNoSegura.get(0);
            System.out.println("Nombre recuperado: " + nombre);

            // Esta línea causará una ClassCastException en tiempo de ejecución
            System.out.println("Intentando obtener un Integer como String...");
            String error = (String) listaNoSegura.get(1);
        } catch (ClassCastException e) {
            System.out.println("ERROR: Se produjo una ClassCastException. No se puede convertir Integer a String.");
        }

        System.out.println("\n--- DEMO CON GENERICS ---");
        // --- Parte 2: Con Generics (Seguro) ---
        List<String> listaSegura = new ArrayList<>();
        listaSegura.add("Juan");
        listaSegura.add("Ana");

        // La siguiente línea ni siquiera compilaría, el error se detecta antes de
        // ejecutar.
        // listaSegura.add(123); // Error de compilación

        // Al recuperar, no necesitamos hacer cast, es más limpio y seguro.
        String nombreSeguro = listaSegura.get(0);
        System.out.println("Nombre recuperado de forma segura: " + nombreSeguro);
    }
}
