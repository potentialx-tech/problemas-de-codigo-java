# Boggle Board

Graphs 07 - Boggle Board · Nivel: Difícil

```text
Recibes un tablero de m x n con letras y una lista de palabras. Regresa
todas las palabras de la lista que se pueden formar en el tablero.
Una palabra se forma con letras de celdas vecinas, en horizontal o en
vertical, y la misma celda no se usa dos veces dentro de una palabra.
El orden de la respuesta no importa.

Ejemplo 1:  board = [["o","a","a","n"],
                     ["e","t","a","e"],
                     ["i","h","k","r"],
                     ["i","f","l","v"]]
            words = ["oath","pea","eat","rain"]
            ->  ["eat","oath"]
  Explicación: "pea" y "rain" no se pueden armar con celdas vecinas.

Ejemplo 2:  board = [["a","b"],["c","d"]],  words = ["abcb"]  ->  []
  Explicación: haría falta usar dos veces la misma "b".

Restricciones:
  m == board.length,  n == board[i].length
  1 <= m, n <= 12
  board[i][j] es una letra minúscula.
  1 <= words.length <= 3 * 10^4
  1 <= words[i].length <= 10
  words[i] tiene solo letras minúsculas y todas son distintas.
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
mvn -q -pl 13-graphs/07-boggle-board test
```

---

© PotentialX — https://potentialx.tech
