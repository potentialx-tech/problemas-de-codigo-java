# Reverse Words In String

Strings 10 - Reverse Words In String · Nivel: Medio

```text
Recibes un texto s con palabras separadas por espacios. Regresa
las palabras en orden inverso, separadas por un solo espacio, sin
espacios al principio ni al final.

Ejemplo 1:  s = "the sky is blue"   ->  "blue is sky the"
Ejemplo 2:  s = "  hello world  "   ->  "world hello"
Ejemplo 3:  s = "a good   example"  ->  "example good a"

Restricciones:
  1 <= s.length <= 10^4
  s tiene letras del alfabeto inglés, dígitos y espacios ' '.
  Hay al menos una palabra en s.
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
mvn -q -pl 04-strings/10-reverse-words-in-string test
```

---

© PotentialX — https://potentialx.tech
