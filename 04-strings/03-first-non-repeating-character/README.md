# First Non-Repeating Character

Strings 03 - First Non-Repeating Character · Nivel: Fácil

```text
Recibes un texto s. Encuentra la primera letra que aparece una
sola vez en todo el texto y regresa su índice. Si todas las
letras se repiten, regresa -1.

Ejemplo 1:  s = "programa"  ->  0
Ejemplo 2:  s = "salsas"    ->  2
Ejemplo 3:  s = "aabb"      ->  -1

Restricciones:
  1 <= s.length <= 10^5
  s tiene solo letras minúsculas del alfabeto inglés.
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
mvn -q -pl 04-strings/03-first-non-repeating-character test
```

---

© PotentialX — https://potentialx.tech
