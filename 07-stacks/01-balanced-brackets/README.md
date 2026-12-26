# Balanced Brackets

Stacks 01 - Balanced Brackets · Nivel: Medio

```text
Dado un texto s con solo ( ) [ ] { }, di si es válido: cada símbolo
que abre debe cerrarse con uno del mismo tipo y en el orden
correcto.

Ejemplo 1:  s = "()"      ->  true
Ejemplo 2:  s = "()[]{}"  ->  true
Ejemplo 3:  s = "(]"      ->  false

Restricciones:
  1 <= s.length <= 10^4
  s tiene solo ()[]{} como caracteres.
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
mvn -q -pl 07-stacks/01-balanced-brackets test
```

---

© PotentialX — https://potentialx.tech
