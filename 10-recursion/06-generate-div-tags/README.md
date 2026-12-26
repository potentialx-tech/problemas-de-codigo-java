# Generate Div Tags

Recursion 06 - Generate Div Tags · Nivel: Difícil

```text
Dado un entero n, regresa todas las cadenas que usan exactamente n
etiquetas de apertura "<div>" y n de cierre "</div>", bien emparejadas:
cada cierre corresponde a una apertura anterior que sigue abierta. El orden
de la respuesta no importa.

Ejemplo 1:  n = 1  ->  ["<div></div>"]
Ejemplo 2:  n = 2  ->  ["<div><div></div></div>", "<div></div><div></div>"]
  Una pareja dentro de otra, o dos parejas seguidas.
Ejemplo 3:  n = 3  ->  5 cadenas, de "<div><div><div></div></div></div>"
                       a "<div></div><div></div><div></div>"

Restricciones:
  1 <= n <= 8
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
mvn -q -pl 10-recursion/06-generate-div-tags test
```

---

© PotentialX — https://potentialx.tech
