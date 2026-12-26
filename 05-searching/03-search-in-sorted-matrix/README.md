# Search In Sorted Matrix

Searching 03 - Search In Sorted Matrix · Nivel: Medio

```text
Recibes una matriz de enteros de m x n y un entero target. Cada
renglón está ordenado de izquierda a derecha y cada columna está
ordenada de arriba hacia abajo. Regresa true si target está en la
matriz y false si no.

Ejemplo 1:
  Entrada: matrix = [[1,4,7,11,15],[2,5,8,12,19],[3,6,9,16,22],
                     [10,13,14,17,24],[18,21,23,26,30]], target = 5
  Salida: true
  Explicación: el 5 está en el renglón 1, columna 1.

Ejemplo 2:
  Entrada: la misma matriz, target = 20
  Salida: false
  Explicación: el 20 no aparece en la matriz.

Restricciones:
  m == matrix.length
  n == matrix[i].length
  1 <= n, m <= 300
  -10^9 <= matrix[i][j] <= 10^9
  Renglones y columnas en orden ascendente.
  -10^9 <= target <= 10^9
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
mvn -q -pl 05-searching/03-search-in-sorted-matrix test
```

---

© PotentialX — https://potentialx.tech
