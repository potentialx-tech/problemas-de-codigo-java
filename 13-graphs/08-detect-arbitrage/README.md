# Detect Arbitrage

Graphs 08 - Detect Arbitrage · Nivel: Muy difícil

```text
Hay n ciudades, numeradas de 0 a n - 1, y una lista de vuelos donde
flights[i] = [from, to, price] es un vuelo directo de from a to con
ese precio. Regresa el precio más barato para ir de src a dst haciendo
como máximo k escalas. Si no hay ruta posible, regresa -1.

Ejemplo 1:  n = 4, flights = [[0,1,100],[1,2,100],[2,0,100],
                              [1,3,600],[2,3,200]],
            src = 0, dst = 3, k = 1  ->  700
  0 -> 1 -> 3 cuesta 700 con una escala; 0 -> 1 -> 2 -> 3 cuesta 400,
  pero usa dos escalas.
Ejemplo 2:  n = 3, flights = [[0,1,100],[1,2,100],[0,2,500]],
            src = 0, dst = 2, k = 1  ->  200
Ejemplo 3:  igual que el 2, pero k = 0  ->  500 (solo el vuelo directo)

Restricciones:
  1 <= n <= 100,  1 <= price <= 10^4
  0 <= from, to < n,  from != to;  sin vuelos repetidos
  0 <= src, dst, k < n,  src != dst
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
mvn -q -pl 13-graphs/08-detect-arbitrage test
```

---

© PotentialX — https://potentialx.tech
