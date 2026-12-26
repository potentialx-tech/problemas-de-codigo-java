# Two-Edge-Connected Graph

Graphs 09 - Two-Edge-Connected Graph · Nivel: Muy difícil

```text
Hay n servidores, numerados de 0 a n - 1, unidos por conexiones no
dirigidas, donde connections[i] = [a, b] une a los servidores a y b.
Todos los servidores están conectados entre sí, directa o
indirectamente. Una conexión es crítica si, al quitarla, algún servidor
ya no puede llegar a otro. Regresa todas las conexiones críticas, en
cualquier orden.

Ejemplo 1:  n = 4, connections = [[0,1],[1,2],[2,0],[1,3]]
            ->  [[1,3]]
  Explicación: 0, 1 y 2 forman un ciclo; si se corta [1,3], el
  servidor 3 queda aislado. [[3,1]] también es válido.

Ejemplo 2:  n = 2, connections = [[0,1]]  ->  [[0,1]]

Restricciones:
  2 <= n <= 10^5
  n - 1 <= connections.length <= 10^5
  0 <= a, b <= n - 1,  a != b
  No hay conexiones repetidas.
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
mvn -q -pl 13-graphs/09-two-edge-connected-graph test
```

---

© PotentialX — https://potentialx.tech
