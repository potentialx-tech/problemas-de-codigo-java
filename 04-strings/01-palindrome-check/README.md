# Palindrome Check

Strings 01 - Palindrome Check · Nivel: Fácil

```text
Dado un texto s, di si es palíndromo considerando solo letras y
números, sin distinguir mayúsculas de minúsculas. Todo lo demás
(espacios, comas, signos) se ignora.

Ejemplo 1:  s = "A man, a plan, a canal: Panama"   ->  true
Ejemplo 2:  s = "race a car"                       ->  false
Ejemplo 3:  s = " "                                ->  true

Restricciones:
  1 <= s.length <= 2 * 10^5
  s tiene solo caracteres ASCII imprimibles.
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
mvn -q -pl 04-strings/01-palindrome-check test
```

---

© PotentialX — https://potentialx.tech
