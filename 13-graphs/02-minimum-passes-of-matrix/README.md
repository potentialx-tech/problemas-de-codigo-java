# Minimum Passes Of Matrix

Graphs 02 - Minimum Passes Of Matrix · Nivel: Medio

```text
Tienes una cuadrícula de m x n donde cada celda vale:
  0: vacía,  1: naranja fresca,  2: naranja podrida.
Cada minuto, toda naranja fresca que toca a una podrida por arriba,
abajo, izquierda o derecha también se pudre. Regresa cuántos minutos
pasan hasta que no quede ninguna fresca, o -1 si alguna nunca se pudre.

Ejemplo 1:  grid = [[2,1,1],[1,1,0],[0,1,1]]  ->  4
  Explicación: la podrida de la esquina tarda 4 minutos en
  alcanzar la de abajo a la derecha.

Ejemplo 2:  grid = [[2,1,1],[0,1,1],[1,0,1]]  ->  -1
  Explicación: la naranja de abajo a la izquierda no toca a nadie.

Ejemplo 3:  grid = [[0,2]]  ->  0
  Explicación: no hay naranjas frescas desde el principio.

Restricciones:
  m == grid.length,  n == grid[i].length
  1 <= m, n <= 10
  grid[i][j] es 0, 1 o 2.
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
mvn -q -pl 13-graphs/02-minimum-passes-of-matrix test
```

---

© PotentialX — https://potentialx.tech
