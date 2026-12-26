# Minimum Characters For Words

Strings 13 - Minimum Characters For Words · Nivel: Medio

```text
Recibes dos arreglos de palabras, words1 y words2. Una palabra b
cabe en a si cada letra de b aparece en a al menos las mismas
veces. Una palabra de words1 es universal si todas las de words2
caben en ella. Regresa las palabras universales de words1.

words1 = ["lemon","apple","orange","grape","mango"]
Ejemplo 1:  words2 = ["e","o"]    ->  ["lemon","orange"]
Ejemplo 2:  words2 = ["p","e"]    ->  ["apple","grape"]
Ejemplo 3:  words2 = ["pp","ae"]  ->  ["apple"]

Restricciones:
  1 <= words1.length, words2.length <= 10^4
  1 <= words1[i].length, words2[i].length <= 10
  Solo letras minúsculas; las de words1 son distintas.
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
mvn -q -pl 04-strings/13-minimum-characters-for-words test
```

---

© PotentialX — https://potentialx.tech
