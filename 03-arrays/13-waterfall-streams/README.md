# Waterfall Streams

Arrays 13 - Waterfall Streams · Nivel: Muy difícil

```text
Se arma una pirámide de copas: 1 copa en el primer renglón, 2 en el
segundo, y así hasta 100 renglones. Cada copa cabe exactamente una
taza. Se vierten poured tazas en la copa de arriba. Cuando una copa
se llena, lo que sobra se reparte en partes iguales entre las dos
copas que tiene debajo, a la izquierda y a la derecha.
Regresa qué tan llena queda la copa número query_glass del renglón
query_row (los dos contados desde 0), como un valor entre 0 y 1.

Ejemplo 1:
  Entrada: poured = 1, query_row = 1, query_glass = 1
  Salida: 0.00000
  Explicación: la única taza se queda en la copa de arriba.

Ejemplo 2:
  Entrada: poured = 2, query_row = 1, query_glass = 1
  Salida: 0.50000
  Explicación: sobra una taza arriba y cada copa del renglón 1
  recibe media.

Ejemplo 3:
  Entrada: poured = 100000009, query_row = 33, query_glass = 17
  Salida: 1.00000

Restricciones:
  0 <= poured <= 10^9
  0 <= query_glass <= query_row < 100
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
mvn -q -pl 03-arrays/13-waterfall-streams test
```

---

© PotentialX — https://potentialx.tech
