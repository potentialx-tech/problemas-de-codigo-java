# BST Traversal

Binary Search Trees 06 - BST Traversal · Nivel: Medio

```text
Te dan la raíz de un árbol binario. Regresa los valores de sus nodos en
recorrido inorden: primero el subárbol izquierdo, luego el nodo y al
final el subárbol derecho.

Ejemplo 1:
  Entrada: root = [1,null,2,3]
  Salida: [1,3,2]

Ejemplo 2:
  Entrada: root = []
  Salida: []

Ejemplo 3:
  Entrada: root = [4,2,6,1,3,5,7]
  Salida: [1,2,3,4,5,6,7]
  Explicación: es un árbol binario de búsqueda; su inorden sale
  ordenado.

Restricciones:
  El número de nodos está en el rango [0, 100].
  -100 <= Node.val <= 100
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
mvn -q -pl 12-binary-search-trees/06-bst-traversal test
```

---

© PotentialX — https://potentialx.tech
