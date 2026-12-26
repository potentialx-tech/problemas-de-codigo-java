# Spiral Traverse

Arrays 06 - Spiral Traverse · Nivel: Medio

```text
Recibes una matriz de m renglones por n columnas. Regresa todos sus
elementos en orden de espiral: empieza en la esquina superior
izquierda, avanza a la derecha, baja, regresa a la izquierda, sube,
y repite hacia el centro.

Ejemplo 1:  matrix = [[1,2,3],[4,5,6],[7,8,9]]
            ->  [1,2,3,6,9,8,7,4,5]
Ejemplo 2:  matrix = [[1,2,3,4],[5,6,7,8],[9,10,11,12]]
            ->  [1,2,3,4,8,12,11,10,9,5,6,7]

Restricciones:
  m == matrix.length,  n == matrix[i].length
  1 <= m, n <= 10
  -100 <= matrix[i][j] <= 100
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
mvn -q -pl 03-arrays/06-spiral-traverse test
```

---

© PotentialX — https://potentialx.tech
