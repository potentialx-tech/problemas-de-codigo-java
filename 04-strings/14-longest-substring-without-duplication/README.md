# Longest Substring Without Duplication

Strings 14 - Longest Substring Without Duplication · Nivel: Difícil

```text
Dado un texto s, calcula el largo del tramo contiguo más largo en el
que ningún carácter se repite.

Ejemplo 1:  s = "abcabcbb"  ->  3   (el tramo "abc")
Ejemplo 2:  s = "bbbbb"     ->  1   (el tramo "b")
Ejemplo 3:  s = "pwwkew"    ->  3   (el tramo "wke")

Restricciones:
  0 <= s.length <= 5 * 10^4
  s trae letras, dígitos, símbolos y espacios.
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
mvn -q -pl 04-strings/14-longest-substring-without-duplication test
```

---

© PotentialX — https://potentialx.tech
