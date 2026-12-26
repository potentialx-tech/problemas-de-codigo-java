# Number of Islands

Graphs 04 - Number of Islands · Nivel: Medio

```text
Te dan un mapa de caracteres '1' (tierra) y '0' (agua). Una isla es
un grupo de tierra unido por arriba, abajo, izquierda o derecha (no
en diagonal), rodeado de agua. Regresa cuántas islas hay.

Ejemplo 1:  grid = ["11110","11010","11000","00000"]   ->  1
Ejemplo 2:  grid = ["11000","11000","00100","00011"]   ->  3
            (cada texto es un renglón de la cuadrícula)

Restricciones:
  m == grid.length,  n == grid[i].length
  1 <= m, n <= 300
  grid[i][j] es '0' o '1'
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
mvn -q -pl 13-graphs/04-number-of-islands test
```

---

© PotentialX — https://potentialx.tech
