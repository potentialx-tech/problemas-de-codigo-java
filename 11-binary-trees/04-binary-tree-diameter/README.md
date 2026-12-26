# Binary Tree Diameter

Binary Trees 04 - Binary Tree Diameter · Nivel: Medio

```text
Te dan la raíz de un árbol binario. Regresa la longitud de su diámetro:
el camino más largo entre dos nodos cualesquiera del árbol. Ese camino
puede pasar por la raíz o no. La longitud se mide en aristas, es decir,
en las conexiones entre nodos.

Ejemplo 1:
  Entrada: root = [1,2,3,4,5]
  Salida: 3
  Explicación: el camino 4 -> 2 -> 1 -> 3 (o 5 -> 2 -> 1 -> 3) tiene
  3 aristas.

Ejemplo 2:
  Entrada: root = [1,2]
  Salida: 1

Restricciones:
  El número de nodos está en el rango [1, 10^4].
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
mvn -q -pl 11-binary-trees/04-binary-tree-diameter test
```

---

© PotentialX — https://potentialx.tech
