# Validate BST

Binary Search Trees 02 - Validate BST · Nivel: Medio

```text
Dada la raíz de un árbol binario, decide si es un árbol binario de
búsqueda válido: en cada nodo, todo lo que cuelga a la izquierda es
estrictamente menor y todo lo que cuelga a la derecha, estrictamente
mayor, y esto también se cumple en todos sus subárboles.

Ejemplo 1:  root = [2,1,3]                 ->  true
Ejemplo 2:  root = [5,1,4,null,null,3,6]   ->  false

Restricciones:
  El número de nodos está en el rango [1, 10^4]
  -2^31 <= Node.val <= 2^31 - 1
```

## Archivos

- [`Solution.java`](Solution.java)
- [`SolutionTest.java`](SolutionTest.java)
- [`TreeNode.java`](TreeNode.java)

## Cómo correrlo

```bash
# el main del video
javac -d out Solution.java TreeNode.java
java -cp out Solution

# las pruebas (desde la raíz del repo)
mvn -q -pl 12-binary-search-trees/02-validate-bst test
```

---

© PotentialX — https://potentialx.tech
