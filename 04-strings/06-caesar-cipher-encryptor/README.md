# Caesar Cipher Encryptor

Strings 06 - Caesar Cipher Encryptor · Nivel: Fácil

```text
Recibes un texto s en minúsculas y un arreglo shifts del mismo
largo. Recorrer una letra es cambiarla por la siguiente del
alfabeto; después de la "z" sigue la "a". Para cada i, recorre
shifts[i] veces cada una de las primeras i + 1 letras de s.
Regresa cómo queda el texto después de todos los recorridos.

Ejemplo 1:  s = "abc", shifts = [3,5,9]  ->  "rpl"
Ejemplo 2:  s = "aaa", shifts = [1,2,3]  ->  "gfd"

Restricciones:
  1 <= s.length <= 10^5,  shifts.length == s.length
  s tiene solo letras minúsculas del alfabeto inglés.
  0 <= shifts[i] <= 10^9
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
mvn -q -pl 04-strings/06-caesar-cipher-encryptor test
```

---

© PotentialX — https://potentialx.tech
