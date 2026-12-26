# River Sizes

Graphs 05 - River Sizes · Nivel: Medio

```text
Recibes una cuadrícula binaria de m x n. Un 1 es tierra y un 0 es agua.
Una isla es un grupo de unos conectados en horizontal o en vertical, y
su área es cuántas celdas tiene. Todo lo que está fuera de la cuadrícula
es agua. Regresa el área de la isla más grande, o 0 si no hay ninguna.

Ejemplo 1:  grid = [[0,0,1,0,0,0,0,1,0,0,0,0,0],
                    [0,0,0,0,0,0,0,1,1,1,0,0,0],
                    [0,1,1,0,1,0,0,0,0,0,0,0,0],
                    [0,1,0,0,1,1,0,0,1,0,1,0,0],
                    [0,1,0,0,1,1,0,0,1,1,1,0,0],
                    [0,0,0,0,0,0,0,0,0,0,1,0,0],
                    [0,0,0,0,0,0,0,1,1,1,0,0,0],
                    [0,0,0,0,0,0,0,1,1,0,0,0,0]]  ->  6
Ejemplo 2:  grid = [[0,0,0,0,0,0,0,0]]  ->  0
Ejemplo 3:  grid = [[1,1,0],[1,0,0],[0,0,1]]  ->  3
  Una isla de 3 en la esquina y otra de 1 abajo; las diagonales no unen.

Restricciones:
  m == grid.length,  n == grid[i].length
  1 <= m, n <= 50
  grid[i][j] es 0 o 1.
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
mvn -q -pl 13-graphs/05-river-sizes test
```

---

© PotentialX — https://potentialx.tech
