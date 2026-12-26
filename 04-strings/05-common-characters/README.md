# Common Characters

Strings 05 - Common Characters · Nivel: Fácil

```text
Recibes un arreglo de palabras words. Regresa todas las letras
que aparecen en todas las palabras, incluidas las repetidas: si
una letra sale dos veces en cada palabra, va dos veces en la
respuesta. El orden de la respuesta no importa.

Ejemplo 1:  words = ["bella","label","roller"]  ->  ["e","l","l"]
Ejemplo 2:  words = ["cool","lock","cook"]     ->  ["c","o"]

Restricciones:
  1 <= words.length <= 100
  1 <= words[i].length <= 100
  words[i] tiene solo letras minúsculas del alfabeto inglés.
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
mvn -q -pl 04-strings/05-common-characters test
```

---

© PotentialX — https://potentialx.tech
