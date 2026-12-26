# Find Kth Largest Value In BST

Binary Search Trees 04 - Find Kth Largest Value In BST · Nivel: Medio

```text
Te dan la raíz de un árbol binario de búsqueda y un entero k. Regresa
el k-ésimo valor más chico del árbol, contando desde 1.

Ejemplo 1:
  Entrada: root = [3,1,4,null,2], k = 1
  Salida: 1

Ejemplo 2:
  Entrada: root = [5,3,6,2,4,null,null,1], k = 3
  Salida: 3
  Explicación: en orden, los valores son 1, 2, 3, 4, 5, 6; el tercero
  es el 3.

Restricciones:
  El número de nodos es n.
  1 <= k <= n <= 10^4
  0 <= Node.val <= 10^4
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
mvn -q -pl 12-binary-search-trees/04-find-kth-largest-value-in-bst test
```

---

© PotentialX — https://potentialx.tech
