# Line Through Points

Arrays 11 - Line Through Points · Nivel: Muy difícil

```text
Recibes un arreglo points donde points[i] = [xi, yi] es un punto en
el plano. Regresa la mayor cantidad de puntos que quedan sobre una
misma línea recta.

Ejemplo 1:
  Entrada: points = [[1,1],[2,2],[3,3]]
  Salida: 3
  Explicación: los tres puntos están sobre la recta y = x.

Ejemplo 2:
  Entrada: points = [[1,1],[3,2],[5,3],[4,1],[2,3],[1,4]]
  Salida: 4
  Explicación: [3,2], [4,1], [2,3] y [1,4] están sobre la recta
  x + y = 5.

Restricciones:
  1 <= points.length <= 300
  points[i].length == 2
  -10^4 <= xi, yi <= 10^4
  Todos los puntos son distintos.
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
mvn -q -pl 03-arrays/11-line-through-points test
```

---

© PotentialX — https://potentialx.tech
