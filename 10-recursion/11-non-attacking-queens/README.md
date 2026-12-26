# Non-Attacking Queens

Recursion 11 - Non-Attacking Queens · Nivel: Muy difícil

```text
Dado n, cuenta de cuántas formas se pueden poner n reinas en un tablero de
ajedrez de n x n sin que ninguna ataque a otra. Dos reinas se atacan si
comparten fila, columna o diagonal.

Ejemplo 1:  n = 4  ->  2
  Por fila, las reinas van en las columnas [1, 3, 0, 2] o [2, 0, 3, 1].
Ejemplo 2:  n = 1  ->  1
Ejemplo 3:  n = 8  ->  92

Restricciones:
  1 <= n <= 9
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
mvn -q -pl 10-recursion/11-non-attacking-queens test
```

---

© PotentialX — https://potentialx.tech
