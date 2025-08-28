package com.jcf.iteration;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase que demuestra la solución moderna para eliminar elementos durante la
 * iteración.
 * Usa removeIf() que es la forma más concisa y funcional de eliminar elementos.
 */
public class EliminarConRemoveIf {
    public static void main(String[] args) {
        List<String> nombres = new ArrayList<>();
        nombres.add("Ana");
        nombres.add("Carlos");
        nombres.add("David");
        System.out.println("Lista original: " + nombres);

        // Usando removeIf para eliminar de forma segura y concisa
        nombres.removeIf(nombre -> nombre.equals("Carlos"));

        System.out.println("Lista después de eliminar: " + nombres);
    }
}
