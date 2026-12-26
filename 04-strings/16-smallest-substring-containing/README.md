# Smallest Substring Containing

Strings 16 - Smallest Substring Containing · Nivel: Muy difícil

```text
Recibes dos textos, s y t. Regresa el pedazo continuo más corto
de s que contenga todos los caracteres de t, con repetidos.
Si no existe, regresa el texto vacío "".

Ejemplo 1:  s = "ADOBECODEBANC", t = "ABC"  ->  "BANC"
Ejemplo 2:  s = "a", t = "a"               ->  "a"
Ejemplo 3:  s = "a", t = "aa"              ->  ""

Restricciones:
  1 <= s.length, t.length <= 10^5
  s y t tienen letras mayúsculas y minúsculas.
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
mvn -q -pl 04-strings/16-smallest-substring-containing test
```

---

© PotentialX — https://potentialx.tech
