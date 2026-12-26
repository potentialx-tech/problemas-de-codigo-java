# One Edit

Strings 12 - One Edit · Nivel: Medio

```text
Recibes dos textos, s y t. Di si están exactamente a una edición
de distancia. Una edición es insertar, borrar o cambiar un
carácter. Si los textos son iguales, la respuesta es false.

Ejemplo 1:  s = "ab",   t = "acb"   ->  true
Ejemplo 2:  s = "",     t = ""      ->  false
Ejemplo 3:  s = "1203", t = "1213"  ->  true

Restricciones:
  0 <= s.length, t.length <= 10^4
  s y t tienen letras minúsculas, mayúsculas y dígitos.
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
mvn -q -pl 04-strings/12-one-edit test
```

---

© PotentialX — https://potentialx.tech
