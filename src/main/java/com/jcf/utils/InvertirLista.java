package com.jcf.utils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Clase que demuestra el uso de Collections.reverse() para invertir una lista.
 * Muestra cómo usar los métodos utilitarios de la clase Collections.
 */
public class InvertirLista {
    public static void main(String[] args) {
        List<String> frutas = new ArrayList<>();
        frutas.add("Manzana");
        frutas.add("Banana");
        frutas.add("Cereza");
        frutas.add("Durazno");

        System.out.println("Lista original: " + frutas);

        // Invertir la lista
        Collections.reverse(frutas);

        System.out.println("Lista invertida: " + frutas);
    }
}
