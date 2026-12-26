# Max Path Sum In Binary Tree

Binary Trees 09 - Max Path Sum In Binary Tree · Nivel: Difícil

```text
Un camino en un árbol binario es una secuencia de nodos donde cada par
de nodos seguidos está unido por una arista, y ningún nodo se repite.
El camino tiene al menos un nodo y no tiene que pasar por la raíz.
Te dan la raíz del árbol: regresa la suma más grande que puede tener un
camino.

Ejemplo 1:
  Entrada: root = [1,2,3]
  Salida: 6
  Explicación: el camino 2 -> 1 -> 3 suma 6.

Ejemplo 2:
  Entrada: root = [-10,9,20,null,null,15,7]
  Salida: 42
  Explicación: el camino 15 -> 20 -> 7 suma 42.

Restricciones:
  El número de nodos está en el rango [1, 3 * 10^4].
  -1000 <= Node.val <= 1000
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
mvn -q -pl 11-binary-trees/09-max-path-sum-in-binary-tree test
```

---

© PotentialX — https://potentialx.tech
