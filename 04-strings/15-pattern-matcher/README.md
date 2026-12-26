# Pattern Matcher

Strings 15 - Pattern Matcher · Nivel: Difícil

```text
Recibes un patrón pattern y un texto s. Di si s sigue el patrón:
a cada letra se le asigna un pedazo no vacío de s, y al
reemplazar las letras por sus pedazos sale s exacto. Letras
iguales, mismo pedazo; letras distintas, pedazos distintos.

Ejemplo 1:  pattern = "abab", s = "redblueredblue"  ->  true
Ejemplo 2:  pattern = "aaaa", s = "asdasdasdasd"    ->  true
Ejemplo 3:  pattern = "aabb", s = "xyzabcxzyabc"    ->  false

Restricciones:
  1 <= pattern.length, s.length <= 20
  pattern y s tienen solo letras minúsculas.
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
mvn -q -pl 04-strings/15-pattern-matcher test
```

---

© PotentialX — https://potentialx.tech
