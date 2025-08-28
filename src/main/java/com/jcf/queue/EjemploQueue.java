package com.jcf.queue;

import java.util.LinkedList;
import java.util.Queue;

/**
 * Clase que demuestra el uso de Queue en Java.
 * Simula una cola de impresión donde los documentos se procesan en orden FIFO.
 */
public class EjemploQueue {
    public static void main(String[] args) {
        // Crear una cola usando LinkedList
        Queue<String> colaDeImpresion = new LinkedList<>();

        // Añadir documentos a la cola (offer es preferible a add)
        colaDeImpresion.offer("Documento1.pdf");
        colaDeImpresion.offer("Foto.jpg");
        colaDeImpresion.offer("Informe.docx");
        System.out.println("Cola de impresión: " + colaDeImpresion);

        // Procesar documentos (sacarlos de la cola)
        System.out.println("Imprimiendo: " + colaDeImpresion.poll()); // Saca "Documento1.pdf"
        System.out.println("Siguiente en cola (sin sacar): " + colaDeImpresion.peek()); // Muestra "Foto.jpg"
        System.out.println("Imprimiendo: " + colaDeImpresion.poll()); // Saca "Foto.jpg"

        // Verificar el estado actual de la cola
        System.out.println("Documentos restantes: " + colaDeImpresion.size());
        System.out.println("Cola de impresión final: " + colaDeImpresion);
    }
}
