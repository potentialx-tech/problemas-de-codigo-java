# Remove Islands

Graphs 06 - Remove Islands · Nivel: Medio

```text
Recibes un tablero de m x n con letras 'X' y 'O'. Una región es un
grupo de 'O' conectadas en horizontal o en vertical. Una región está
rodeada si ninguna de sus celdas está en el borde del tablero. Cambia,
en el mismo tablero, todas las 'O' de las regiones rodeadas por 'X'.
No regresas nada.

Ejemplo 1:  board = [["X","X","X","X"],
                     ["X","O","O","X"],
                     ["X","X","O","X"],
                     ["X","O","X","X"]]
            ->  [["X","X","X","X"],
                 ["X","X","X","X"],
                 ["X","X","X","X"],
                 ["X","O","X","X"]]
  Explicación: la 'O' de la última fila toca el borde y se queda.
  Las tres del centro están rodeadas y se convierten en 'X'.

Ejemplo 2:  board = [["X"]]  ->  [["X"]]

Restricciones:
  m == board.length,  n == board[i].length
  1 <= m, n <= 200
  board[i][j] es 'X' u 'O'.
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
mvn -q -pl 13-graphs/06-remove-islands test
```

---

© PotentialX — https://potentialx.tech
