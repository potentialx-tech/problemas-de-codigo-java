# Validate Subsequence

Arrays 03 - Validate Subsequence · Nivel: Fácil

```text
Recibes dos cadenas, s y t. Regresa true si s es subsecuencia de t:
es decir, si puedes obtener s borrando cero o más letras de t sin
cambiar el orden de las que quedan. Si no, regresa false.

Ejemplo 1:  s = "abc", t = "ahbgdc"  ->  true
Ejemplo 2:  s = "axc", t = "ahbgdc"  ->  false

Restricciones:
  0 <= s.length <= 100
  0 <= t.length <= 10^4
  s y t tienen solo letras minúsculas del inglés.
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
mvn -q -pl 03-arrays/03-validate-subsequence test
```

---

© PotentialX — https://potentialx.tech
