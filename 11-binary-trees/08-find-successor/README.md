# Find Successor

Binary Trees 08 - Find Successor · Nivel: Medio

```text
Te dan un nodo de un árbol binario de búsqueda. No tienes la raíz, pero
cada nodo conoce a su padre además de sus dos hijos. Regresa el sucesor
en inorden de ese nodo: el que sigue inmediatamente después de él en un
recorrido inorden. Si no tiene sucesor, regresa null.

Ejemplo 1:
  Entrada: tree = [2,1,3], node = 1
  Salida: 2
  Explicación: el inorden es 1, 2, 3; después del 1 viene el 2.

Ejemplo 2:
  Entrada: tree = [5,3,6,2,4,null,null,1], node = 6
  Salida: null
  Explicación: el 6 es el último del inorden.

Ejemplo 3:
  Entrada: tree = [5,3,6,2,4,null,null,1], node = 4
  Salida: 5
  Explicación: el 4 no tiene hijo derecho; hay que subir hasta el 5.

Restricciones:
  El número de nodos está en el rango [1, 10^4].
  -10^5 <= Node.val <= 10^5
  Todos los valores son distintos.
```

## Archivos

- [`Solution.java`](Solution.java)
- [`SolutionTest.java`](SolutionTest.java)

## Cómo correrlo

```bash
# el main del video
javac -d out Solution.java
java -cp out Solution

# las pruebas (desde la raíz del repo)
mvn -q -pl 11-binary-trees/08-find-successor test
```

---

© PotentialX — https://potentialx.tech
