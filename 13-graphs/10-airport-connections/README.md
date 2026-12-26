# Airport Connections

Graphs 10 - Airport Connections · Nivel: Muy difícil

```text
Recibes un grafo dirigido y sin ciclos con n nodos, numerados de 0 a
n - 1, y una lista de aristas donde edges[i] = [from, to] es una arista
de from hacia to. Encuentra el conjunto más pequeño de nodos desde el
cual se puede llegar a todos los nodos del grafo. Se garantiza que esa
solución es única. Regresa los nodos en cualquier orden.

Ejemplo 1:  n = 6, edges = [[0,1],[0,2],[2,5],[3,4],[4,2]]
            ->  [0,3]
  Explicación: desde 0 llegas a 1, 2 y 5; desde 3 llegas a 4, 2 y 5.
  Ningún nodo solo alcanza a todos.

Ejemplo 2:  n = 5, edges = [[0,1],[2,1],[3,1],[1,4],[2,4]]
            ->  [0,2,3]
  Explicación: a 0, 2 y 3 no llega ninguna arista, así que hay que
  empezar en ellos.

Restricciones:
  2 <= n <= 10^5
  1 <= edges.length <= min(10^5, n * (n - 1) / 2)
  edges[i].length == 2
  0 <= from, to < n
  Todas las aristas son distintas.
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
mvn -q -pl 13-graphs/10-airport-connections test
```

---

© PotentialX — https://potentialx.tech
