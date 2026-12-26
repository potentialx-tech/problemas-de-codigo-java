# Invert Binary Tree

Binary Trees 07 - Invert Binary Tree · Nivel: Medio

```text
Te dan la raíz de un árbol binario. Inviértelo, es decir, cámbialo por
su reflejo: en cada nodo, el hijo izquierdo pasa a la derecha y el
derecho a la izquierda. Regresa la raíz.

Ejemplo 1:
  Entrada: root = [4,2,7,1,3,6,9]
  Salida: [4,7,2,9,6,3,1]

Ejemplo 2:
  Entrada: root = [2,1,3]
  Salida: [2,3,1]

Ejemplo 3:
  Entrada: root = []
  Salida: []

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
mvn -q -pl 11-binary-trees/07-invert-binary-tree test
```

---

© PotentialX — https://potentialx.tech
