#!/bin/bash

echo "=== Java Collection Framework - Ejemplos Educativos ==="
echo ""

# Compilar el proyecto
echo "Compilando el proyecto..."
javac -cp . -d target/classes src/main/java/com/jcf/**/*.java
if [ $? -ne 0 ]; then
    echo "Error en la compilación"
    exit 1
fi
echo "Compilación exitosa!"
echo ""

# Función para ejecutar un ejemplo
run_example() {
    local class_name=$1
    local description=$2
    echo "=== $description ==="
    echo "Clase: $class_name"
    echo "Salida:"
    java -cp target/classes "$class_name"
    echo ""
    echo "----------------------------------------"
    echo ""
}

# Ejecutar todos los ejemplos
run_example "com.jcf.foundations.ArrayProblem" "Problema de Arrays de Tamaño Fijo"
run_example "com.jcf.foundations.GenericsDemo" "Demostración de Generics"
run_example "com.jcf.list.EjemploArrayList" "Ejemplo de ArrayList"
run_example "com.jcf.list.EjemploLinkedList" "Ejemplo de LinkedList"
run_example "com.jcf.set.EliminarDuplicados" "Eliminación de Duplicados con Set"
run_example "com.jcf.map.EjemploHashMap" "Ejemplo de HashMap"
run_example "com.jcf.queue.EjemploQueue" "Ejemplo de Queue (Cola de Impresión)"
run_example "com.jcf.iteration.ConcurrentModificationProblem" "Problema de Modificación Concurrente"
run_example "com.jcf.iteration.EliminarConIterator" "Eliminación Segura con Iterator"
run_example "com.jcf.iteration.EliminarConRemoveIf" "Eliminación Moderna con removeIf"
run_example "com.jcf.utils.EncontrarMaximo" "Encontrar Máximo con Collections.max()"
run_example "com.jcf.utils.InvertirLista" "Invertir Lista con Collections.reverse()"
run_example "com.jcf.utils.EjercicioPractico" "Ejercicio Práctico Combinado"

echo "=== Todos los ejemplos han sido ejecutados ==="
echo "Para ejecutar un ejemplo específico, usa:"
echo "java -cp target/classes <nombre.completo.de.la.clase>"
