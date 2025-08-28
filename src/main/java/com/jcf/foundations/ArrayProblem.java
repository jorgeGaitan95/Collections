package com.jcf.foundations;

import java.util.Arrays;

/**
 * Clase que demuestra el problema de los arrays de tamaño fijo en Java.
 * Muestra la ineficiencia de tener que crear un nuevo array y copiar elementos
 * cuando se necesita más espacio.
 */
public class ArrayProblem {
    public static void main(String[] args) {
        // 1. Creamos un array con un tamaño fijo inicial
        String[] estudiantes = new String[3];
        estudiantes[0] = "Ana";
        estudiantes[1] = "Carlos";
        estudiantes[2] = "Beatriz";
        System.out.println("Array original: " + Arrays.toString(estudiantes));

        // 2. ¡Problema! Llega un nuevo estudiante y no hay espacio.
        // Necesitamos crear un nuevo array más grande y copiar todo manualmente.
        String[] nuevoArray = new String[4];
        for (int i = 0; i < estudiantes.length; i++) {
            nuevoArray[i] = estudiantes[i];
        }

        // 3. Ahora sí podemos añadir al nuevo estudiante
        nuevoArray[3] = "David";

        // 4. Reemplazamos la referencia al array original
        estudiantes = nuevoArray;
        System.out.println("Array después de redimensionar: " + Arrays.toString(estudiantes));
        System.out.println("Este proceso es ineficiente y propenso a errores.");
    }
}
