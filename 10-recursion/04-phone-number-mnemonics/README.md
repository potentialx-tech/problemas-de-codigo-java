# Phone Number Mnemonics

Recursion 04 - Phone Number Mnemonics · Nivel: Medio

```text
En el teclado de un teléfono, cada dígito del 2 al 9 tiene letras:
2 abc, 3 def, 4 ghi, 5 jkl, 6 mno, 7 pqrs, 8 tuv, 9 wxyz. El 0 y el 1 no
tienen letras y se representan a sí mismos. Dado un número de teléfono
como cadena de dígitos, regresa todas las palabras que se pueden formar
eligiendo un carácter por dígito, en cualquier orden.

Ejemplo 1:  phone = "2"  ->  ["a", "b", "c"]
Ejemplo 2:  phone = "23"
  ->  ["ad", "ae", "af", "bd", "be", "bf", "cd", "ce", "cf"]
  3 opciones por 3 opciones: 9 palabras.
Ejemplo 3:  phone = "1905"
  ->  ["1w0j", "1w0k", "1w0l", "1x0j", ... , "1z0l"]
  El 1 y el 0 se quedan fijos: 4 * 3 = 12 palabras.

Restricciones:
  1 <= phone.length <= 10
  phone tiene solo dígitos del 0 al 9.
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
mvn -q -pl 10-recursion/04-phone-number-mnemonics test
```

---

© PotentialX — https://potentialx.tech
