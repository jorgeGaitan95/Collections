# Java Collection Framework - Ejemplos Educativos

Este proyecto contiene una colección completa de ejemplos educativos sobre el Java Collection Framework, organizados por paquetes temáticos.

## Estructura del Proyecto

```
src/main/java/com/jcf/
├── foundations/          # Conceptos fundamentales
│   ├── ArrayProblem.java
│   └── GenericsDemo.java
├── list/                 # Implementaciones de List
│   ├── EjemploArrayList.java
│   └── EjemploLinkedList.java
├── set/                  # Implementaciones de Set
│   └── EliminarDuplicados.java
├── map/                  # Implementaciones de Map
│   └── EjemploHashMap.java
├── queue/                # Implementaciones de Queue
│   └── EjemploQueue.java
├── iteration/            # Patrones de iteración
│   ├── ConcurrentModificationProblem.java
│   ├── EliminarConIterator.java
│   └── EliminarConRemoveIf.java
└── utils/                # Utilidades de Collections
    ├── EncontrarMaximo.java
    ├── InvertirLista.java
    └── EjercicioPractico.java
```

## Paquetes y Clases

### com.jcf.foundations
- **ArrayProblem.java**: Demuestra el problema de los arrays de tamaño fijo
- **GenericsDemo.java**: Muestra la importancia de los Generics

### com.jcf.list
- **EjemploArrayList.java**: Uso completo de ArrayList
- **EjemploLinkedList.java**: Uso de LinkedList con operaciones específicas

### com.jcf.set
- **EliminarDuplicados.java**: Eliminación de duplicados usando Set

### com.jcf.map
- **EjemploHashMap.java**: Uso completo de HashMap

### com.jcf.queue
- **EjemploQueue.java**: Simulación de cola de impresión

### com.jcf.iteration
- **ConcurrentModificationProblem.java**: Problema de modificación concurrente
- **EliminarConIterator.java**: Solución segura con Iterator
- **EliminarConRemoveIf.java**: Solución moderna con removeIf

### com.jcf.utils
- **EncontrarMaximo.java**: Uso de Collections.max()
- **InvertirLista.java**: Uso de Collections.reverse()
- **EjercicioPractico.java**: Ejercicio que combina múltiples conceptos

## Compilación y Ejecución

### Compilar el proyecto:
```bash
javac -cp . -d target/classes src/main/java/com/jcf/**/*.java
```

### Ejecutar una clase específica:
```bash
java -cp target/classes com.jcf.foundations.ArrayProblem
java -cp target/classes com.jcf.list.EjemploArrayList
java -cp target/classes com.jcf.utils.EjercicioPractico
```

## Características del Código

- **Código limpio y bien comentado** para fines educativos
- **Cada clase es ejecutable** con su propio método main
- **Ejemplos prácticos** que demuestran casos de uso reales
- **Organización temática** por paquetes
- **Comentarios explicativos** en español para facilitar el aprendizaje

## Conceptos Cubiertos

1. **Fundamentos**: Arrays vs Collections, Generics
2. **Listas**: ArrayList, LinkedList
3. **Conjuntos**: HashSet para eliminar duplicados
4. **Mapas**: HashMap para pares clave-valor
5. **Colas**: Queue para procesamiento FIFO
6. **Iteración**: Patrones seguros para modificar colecciones
7. **Utilidades**: Métodos estáticos de Collections

## Notas Importantes

- El código está diseñado para ser educativo y demostrativo
- Cada ejemplo incluye comentarios explicativos
- Se muestran tanto patrones correctos como incorrectos (con manejo de excepciones)
- Los ejemplos son autocontenidos y pueden ejecutarse independientemente
