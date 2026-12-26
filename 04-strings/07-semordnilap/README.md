# Semordnilap

Strings 07 - Semordnilap · Nivel: Fácil

```text
Recibes un arreglo words de palabras distintas, todas de dos
letras. Dos palabras forman pareja si una es la otra escrita al
revés. Cada palabra puede estar en una sola pareja. Regresa el
número máximo de parejas que puedes formar.

Ejemplo 1:  words = ["cd","ac","dc","ca","zz"]  ->  2
Ejemplo 2:  words = ["ab","ba","cc"]            ->  1
Ejemplo 3:  words = ["aa","ab"]                 ->  0

Restricciones:
  1 <= words.length <= 50,  words[i].length == 2
  Las palabras de words son distintas.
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
mvn -q -pl 04-strings/07-semordnilap test
```

---

© PotentialX — https://potentialx.tech
