# Sum BSTs

Binary Search Trees 09 - Sum BSTs · Nivel: Difícil

```text
Te dan la raíz de un árbol binario. Entre todos sus subárboles que sean
árboles binarios de búsqueda válidos, encuentra el que tenga la mayor
suma de valores y regresa esa suma. Un subárbol es un nodo con todos sus
descendientes. Si todas las sumas son negativas, regresa 0, que es la
suma de un subárbol vacío.

Ejemplo 1:
  Entrada: root = [1,4,3,2,4,2,5,null,null,null,null,null,null,4,6]
  Salida: 20
  Explicación: el subárbol con raíz en el 3 es un BST y suma 20.

Ejemplo 2:
  Entrada: root = [4,3,null,1,2]
  Salida: 2
  Explicación: el mejor BST es la hoja 2 sola.

Ejemplo 3:
  Entrada: root = [-4,-2,-5]
  Salida: 0
  Explicación: todos los valores son negativos; conviene el vacío.

Restricciones:
  El número de nodos está en el rango [1, 4 * 10^4].
  -4 * 10^4 <= Node.val <= 4 * 10^4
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
mvn -q -pl 12-binary-search-trees/09-sum-bsts test
```

---

© PotentialX — https://potentialx.tech
