# Min Height BST

Binary Search Trees 05 - Min Height BST · Nivel: Medio

```text
Te dan un arreglo de enteros ordenado de menor a mayor y sin repetidos.
Conviértelo en un árbol binario de búsqueda balanceado en altura: en
cada nodo, las alturas de sus dos lados difieren a lo mucho en 1.
Regresa la raíz. Puede haber más de una respuesta válida.

Ejemplo 1:
  Entrada: nums = [-10,-3,0,5,9]
  Salida: [0,-10,5,null,-3,null,9]
  Explicación: [0,-3,9,-10,null,5] también es válido.

Ejemplo 2:
  Entrada: nums = [1,3]
  Salida: [1,null,3]
  Explicación: [3,1] también es válido.

Restricciones:
  1 <= nums.length <= 10^4
  -10^4 <= nums[i] <= 10^4
  nums está ordenado de forma estrictamente creciente.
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
mvn -q -pl 12-binary-search-trees/05-min-height-bst test
```

---

© PotentialX — https://potentialx.tech
