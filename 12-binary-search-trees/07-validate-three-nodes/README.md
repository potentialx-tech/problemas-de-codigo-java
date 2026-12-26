# Validate Three Nodes

Binary Search Trees 07 - Validate Three Nodes · Nivel: Difícil

```text
Te dan un árbol binario de búsqueda y dos de sus nodos, p y q. Regresa
su ancestro común más bajo: el nodo más profundo que tiene a p y a q en
su subárbol. Un nodo cuenta como ancestro de sí mismo.

Ejemplo 1:
  Entrada: root = [6,2,8,0,4,7,9,null,null,3,5], p = 2, q = 8
  Salida: 6

Ejemplo 2:
  Entrada: root = [6,2,8,0,4,7,9,null,null,3,5], p = 2, q = 4
  Salida: 2
  Explicación: el 2 es ancestro del 4 y también de sí mismo.

Ejemplo 3:
  Entrada: root = [2,1], p = 2, q = 1
  Salida: 2

Restricciones:
  El número de nodos está en el rango [2, 10^5].
  -10^9 <= Node.val <= 10^9
  Todos los valores son distintos.
  p != q, y los dos están en el árbol.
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
mvn -q -pl 12-binary-search-trees/07-validate-three-nodes test
```

---

© PotentialX — https://potentialx.tech
