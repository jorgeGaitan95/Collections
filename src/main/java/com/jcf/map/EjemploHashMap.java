package com.jcf.map;

import java.util.HashMap;
import java.util.Map;

/**
 * Clase que demuestra el uso de HashMap en Java.
 * Muestra operaciones básicas como añadir, actualizar, acceder y recorrer un
 * mapa.
 */
public class EjemploHashMap {
    public static void main(String[] args) {
        // Crear un mapa de estudiante -> calificación
        Map<String, Integer> calificaciones = new HashMap<>();

        // Añadir entradas
        calificaciones.put("Ana", 95);
        calificaciones.put("Carlos", 87);
        calificaciones.put("Beatriz", 92);
        calificaciones.put("David", 78);

        // Actualizar un valor
        calificaciones.put("Ana", 97); // Sobrescribe el valor anterior
        System.out.println("Mapa después de añadir y actualizar: " + calificaciones);

        // Acceder a un valor por su clave
        System.out.println("Calificación de Ana: " + calificaciones.get("Ana"));

        // Verificar si existe una clave
        if (calificaciones.containsKey("Eduardo")) {
            System.out.println("Eduardo tiene calificación registrada");
        } else {
            System.out.println("Eduardo no tiene calificación registrada");
        }

        // Recorrer un mapa (usando Entry)
        System.out.println("--- Calificaciones ---");
        for (Map.Entry<String, Integer> entrada : calificaciones.entrySet()) {
            System.out.println(entrada.getKey() + ": " + entrada.getValue());
        }
    }
}
