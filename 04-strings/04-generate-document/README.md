# Generate Document

Strings 04 - Generate Document · Nivel: Fácil

```text
Recibes dos textos, ransomNote y magazine. Di si puedes armar
ransomNote usando letras de magazine. Cada letra de magazine
se puede usar una sola vez.

Ejemplo 1:  ransomNote = "a",  magazine = "b"    ->  false
Ejemplo 2:  ransomNote = "aa", magazine = "ab"   ->  false
Ejemplo 3:  ransomNote = "aa", magazine = "aab"  ->  true

Restricciones:
  1 <= ransomNote.length, magazine.length <= 10^5
  Los dos textos tienen solo letras minúsculas del alfabeto inglés.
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
mvn -q -pl 04-strings/04-generate-document test
```

---

© PotentialX — https://potentialx.tech
