# Find Closest Value In BST

Binary Search Trees 01 - Find Closest Value In BST · Nivel: Fácil

```text
Te dan la raíz de un árbol binario de búsqueda y un número target, que
puede tener decimales. Regresa el valor del árbol que esté más cerca de
target. Si hay dos igual de cerca, regresa el más chico.

Ejemplo 1:
  Entrada: root = [4,2,5,1,3], target = 3.714286
  Salida: 4

Ejemplo 2:
  Entrada: root = [1], target = 4.428571
  Salida: 1

Ejemplo 3:
  Entrada: root = [4,2,5,1,3], target = 3.5
  Salida: 3
  Explicación: el 3 y el 4 están a 0.5; gana el más chico.

Restricciones:
  El número de nodos está en el rango [1, 10^4].
  0 <= Node.val <= 10^9
  -10^9 <= target <= 10^9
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
mvn -q -pl 12-binary-search-trees/01-find-closest-value-in-bst test
```

---

© PotentialX — https://potentialx.tech
