# Longest Balanced Substring

Strings 17 - Longest Balanced Substring · Nivel: Muy difícil

```text
Recibes un texto s hecho solo de '(' y ')'. Regresa el largo del
pedazo continuo más largo que esté bien formado: cada uno que
abre se cierra después, y ninguno cierra sin haber abierto.

Ejemplo 1:  s = "(()"     ->  2
Ejemplo 2:  s = ")()())"  ->  4
Ejemplo 3:  s = ""        ->  0

Restricciones:
  0 <= s.length <= 3 * 10^4
  s[i] es '(' o ')'.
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
mvn -q -pl 04-strings/17-longest-balanced-substring test
```

---

© PotentialX — https://potentialx.tech
