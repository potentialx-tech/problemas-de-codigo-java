# Solve Sudoku

Recursion 09 - Solve Sudoku · Nivel: Difícil

```text
Recibes un sudoku de 9 x 9 a medio llenar; un 0 marca una casilla vacía.
Llena todas las casillas vacías con dígitos del 1 al 9 de modo que cada
fila, cada columna y cada uno de los nueve bloques de 3 x 3 tenga cada
dígito exactamente una vez. Regresa el tablero resuelto.

Ejemplo 1:
  board = [[5,3,0,0,7,0,0,0,0],      ->  [[5,3,4,6,7,8,9,1,2],
           [6,0,0,1,9,5,0,0,0],           [6,7,2,1,9,5,3,4,8],
           [0,9,8,0,0,0,0,6,0],           [1,9,8,3,4,2,5,6,7],
           [8,0,0,0,6,0,0,0,3],           [8,5,9,7,6,1,4,2,3],
           [4,0,0,8,0,3,0,0,1],           [4,2,6,8,5,3,7,9,1],
           [7,0,0,0,2,0,0,0,6],           [7,1,3,9,2,4,8,5,6],
           [0,6,0,0,0,0,2,8,0],           [9,6,1,5,3,7,2,8,4],
           [0,0,0,4,1,9,0,0,5],           [2,8,7,4,1,9,6,3,5],
           [0,0,0,0,8,0,0,7,9]]           [3,4,5,2,8,6,1,7,9]]
Ejemplo 2:
  board = [[0,0,3,0,2,0,6,0,0],      ->  fila 1: [4,8,3,9,2,1,6,5,7]
           [9,0,0,3,0,5,0,0,1],
           [0,0,1,8,0,6,4,0,0],
           [0,0,8,1,0,2,9,0,0],
           [7,0,0,0,0,0,0,0,8],
           [0,0,6,7,0,8,2,0,0],
           [0,0,2,6,0,9,5,0,0],
           [8,0,0,2,0,3,0,0,9],
           [0,0,5,0,1,0,3,0,0]]

Restricciones:
  board es de 9 x 9 y cada casilla tiene un dígito del 0 al 9.
  El sudoku tiene exactamente una solución.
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
mvn -q -pl 10-recursion/09-solve-sudoku test
```

---

© PotentialX — https://potentialx.tech
