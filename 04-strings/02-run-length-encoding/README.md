# Run-Length Encoding

Strings 02 - Run-Length Encoding · Nivel: Fácil

```text
Recibes un arreglo de caracteres chars. Comprímelo en el mismo
arreglo: cada grupo de caracteres iguales seguidos se escribe
como el carácter y, si el grupo tiene más de uno, su tamaño,
con un dígito por casilla. Regresa la nueva longitud. Solo
puedes usar memoria extra constante.

Ejemplo 1:  chars = ["a","a","b","b","c","c","c"]
            -> 6, empieza con ["a","2","b","2","c","3"]
Ejemplo 2:  chars = ["a"]
            -> 1, queda ["a"]
Ejemplo 3:  chars = ["a", y doce veces "b"]
            -> 4, empieza con ["a","b","1","2"]

Restricciones:
  1 <= chars.length <= 2000
  chars[i] es una letra, un dígito o un símbolo.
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
mvn -q -pl 04-strings/02-run-length-encoding test
```

---

© PotentialX — https://potentialx.tech
