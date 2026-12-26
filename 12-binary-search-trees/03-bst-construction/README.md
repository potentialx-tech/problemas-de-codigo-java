# BST Construction

Binary Search Trees 03 - BST Construction · Nivel: Medio

```text
Te dan la raíz de un árbol binario de búsqueda y un valor key. Borra el
nodo que tiene ese valor, si existe, y regresa la raíz del árbol
resultante, que tiene que seguir siendo un árbol binario de búsqueda.

Ejemplo 1:
  Entrada: root = [5,3,6,2,4,null,7], key = 3
  Salida: [5,4,6,2,null,null,7]
  Explicación: el 3 tiene dos hijos; su lugar lo toma el 4, que es el
  siguiente valor en orden. [5,2,6,null,4,null,7] también es válido.

Ejemplo 2:
  Entrada: root = [5,3,6,2,4,null,7], key = 0
  Salida: [5,3,6,2,4,null,7]
  Explicación: el 0 no está en el árbol.

Ejemplo 3:
  Entrada: root = [], key = 0
  Salida: []

Restricciones:
  El número de nodos está en el rango [0, 10^4].
  -10^5 <= Node.val <= 10^5
  Todos los valores son distintos.
  -10^5 <= key <= 10^5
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
mvn -q -pl 12-binary-search-trees/03-bst-construction test
```

---

© PotentialX — https://potentialx.tech
