# Height Balanced Binary Tree

Binary Trees 06 - Height Balanced Binary Tree · Nivel: Medio

```text
Te dan la raíz de un árbol binario. Di si está balanceado en altura: en
cada nodo, la altura de su subárbol izquierdo y la de su subárbol
derecho difieren a lo mucho en 1.

Ejemplo 1:
  Entrada: root = [3,9,20,null,null,15,7]
  Salida: true

Ejemplo 2:
  Entrada: root = [1,2,2,3,3,null,null,4,4]
  Salida: false
  Explicación: en la raíz, el lado izquierdo mide 3 y el derecho 1.

Ejemplo 3:
  Entrada: root = []
  Salida: true
  Explicación: un árbol vacío está balanceado.

Restricciones:
  El número de nodos está en el rango [0, 5000].
  -10^4 <= Node.val <= 10^4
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
mvn -q -pl 11-binary-trees/06-height-balanced-binary-tree test
```

---

© PotentialX — https://potentialx.tech
