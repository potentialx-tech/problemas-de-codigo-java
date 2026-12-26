# Number Of Binary Tree Topologies

Recursion 10 - Number Of Binary Tree Topologies · Nivel: Muy difícil

```text
Dado un entero n, regresa cuántas formas distintas puede tener un árbol
binario de n nodos. Solo cuenta la forma: dónde hay un hijo izquierdo y
dónde uno derecho, no los valores de los nodos. Un árbol vacío, con n = 0,
tiene una sola forma.

Ejemplo 1:  n = 1  ->  1
Ejemplo 2:  n = 3  ->  5
  Dos a la izquierda, dos a la derecha, uno de cada lado,
  y dos en zigzag (izquierda-derecha y derecha-izquierda).
Ejemplo 3:  n = 4  ->  14

Restricciones:
  0 <= n <= 19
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
mvn -q -pl 10-recursion/10-number-of-binary-tree-topologies test
```

---

© PotentialX — https://potentialx.tech
