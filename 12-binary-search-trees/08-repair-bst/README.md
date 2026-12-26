# Repair BST

Binary Search Trees 08 - Repair BST · Nivel: Difícil

```text
Te dan la raíz de un árbol binario de búsqueda en el que los valores de
exactamente dos nodos se intercambiaron por error. Repara el árbol sin
cambiar su estructura: solo regresa esos dos valores a su lugar.

Ejemplo 1:
  Entrada: root = [1,3,null,null,2]
  Salida: [3,1,null,null,2]
  Explicación: el 3 no puede estar a la izquierda del 1; al
  intercambiar el 1 y el 3, el árbol queda válido.

Ejemplo 2:
  Entrada: root = [3,1,4,null,null,2]
  Salida: [2,1,4,null,null,3]
  Explicación: el 2 no puede estar a la derecha del 3; se intercambian
  el 2 y el 3.

Restricciones:
  El número de nodos está en el rango [2, 1000].
  -2^31 <= Node.val <= 2^31 - 1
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
mvn -q -pl 12-binary-search-trees/08-repair-bst test
```

---

© PotentialX — https://potentialx.tech
