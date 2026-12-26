# Longest String Chain

Dynamic Programming 06 - Longest String Chain · Nivel: Muy difícil

```text
Recibes una lista de palabras en minúsculas. La palabra A es
predecesora de B si puedes insertar exactamente una letra en cualquier
lugar de A, sin mover las demás, y obtener B. Una cadena es una
secuencia de palabras donde cada una es predecesora de la siguiente.
Regresa el largo de la cadena más larga que se puede armar con
palabras de la lista. Una sola palabra es una cadena de largo 1.

Ejemplo 1:  words = ["a","b","ba","bca","bda","bdca"]  ->  4
  Explicación: "a" -> "ba" -> "bda" -> "bdca".

Ejemplo 2:  words = ["xbc","pcxbcf","xb","cxbc","pcxbc"]  ->  5
  Explicación: "xb" -> "xbc" -> "cxbc" -> "pcxbc" -> "pcxbcf".

Ejemplo 3:  words = ["abcd","dbqca"]  ->  1
  Explicación: las letras no quedan en el mismo orden.

Restricciones:
  1 <= words.length <= 1000
  1 <= words[i].length <= 16
  words[i] tiene solo letras minúsculas.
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
mvn -q -pl 15-dynamic-programming/06-longest-string-chain test
```

---

© PotentialX — https://potentialx.tech
