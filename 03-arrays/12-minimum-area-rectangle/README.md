# Minimum Area Rectangle

Arrays 12 - Minimum Area Rectangle · Nivel: Muy difícil

```text
Recibes un arreglo points donde points[i] = [xi, yi] es un punto en
el plano. Regresa el área mínima de un rectángulo con lados
paralelos a los ejes X y Y cuyas cuatro esquinas sean puntos del
arreglo. Si no se puede formar ninguno, regresa 0.

Ejemplo 1:
  Entrada: points = [[1,1],[1,3],[3,1],[3,3],[2,2]]
  Salida: 4
  Explicación: el cuadrado con esquinas en (1,1) y (3,3).

Ejemplo 2:
  Entrada: points = [[1,1],[1,3],[3,1],[3,3],[4,1],[4,3]]
  Salida: 2
  Explicación: el rectángulo con esquinas en (3,1) y (4,3).

Ejemplo 3:
  Entrada: points = [[1,1],[2,2],[3,3]]
  Salida: 0
  Explicación: con estos puntos no se forma ningún rectángulo.

Restricciones:
  1 <= points.length <= 500
  points[i].length == 2
  0 <= xi, yi <= 4 * 10^4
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
mvn -q -pl 03-arrays/12-minimum-area-rectangle test
```

---

© PotentialX — https://potentialx.tech
