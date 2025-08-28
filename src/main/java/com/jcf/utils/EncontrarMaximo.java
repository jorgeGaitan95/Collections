package com.jcf.utils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Clase que demuestra el uso de Collections.max() para encontrar el valor
 * máximo.
 * Muestra cómo usar los métodos utilitarios de la clase Collections.
 */
public class EncontrarMaximo {
    public static void main(String[] args) {
        List<Integer> numeros = new ArrayList<>();
        numeros.add(23);
        numeros.add(45);
        numeros.add(12);
        numeros.add(78);
        numeros.add(34);

        // Encontrar el máximo
        Integer maximo = Collections.max(numeros);

        System.out.println("Lista: " + numeros);
        System.out.println("Valor máximo: " + maximo);
    }
}
