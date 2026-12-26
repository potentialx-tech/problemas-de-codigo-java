# Longest Palindromic Substring

Strings 09 - Longest Palindromic Substring · Nivel: Medio

```text
Recibes un texto s. Regresa el pedazo continuo más largo de s
que se lea igual de izquierda a derecha que de derecha a
izquierda. Si hay varios del mismo largo, cualquiera es válido.

Ejemplo 1:  s = "babad"  ->  "bab"  ("aba" también vale)
Ejemplo 2:  s = "cbbd"   ->  "bb"

Restricciones:
  1 <= s.length <= 1000
  s tiene solo dígitos y letras del alfabeto inglés.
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
mvn -q -pl 04-strings/09-longest-palindromic-substring test
```

---

© PotentialX — https://potentialx.tech
