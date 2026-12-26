# Min Rewards

Arrays 10 - Min Rewards · Nivel: Difícil

```text
Hay n niños formados en fila y cada uno tiene una calificación,
ratings[i]. Vas a repartirles dulces con dos reglas:
  - Cada niño recibe por lo menos un dulce.
  - Un niño con calificación más alta que un vecino de al lado
    recibe más dulces que ese vecino.
Regresa la menor cantidad total de dulces que necesitas.

Ejemplo 1:
  Entrada: ratings = [1,0,2]
  Salida: 5
  Explicación: repartes 2, 1 y 2 dulces.

Ejemplo 2:
  Entrada: ratings = [1,2,2]
  Salida: 4
  Explicación: repartes 1, 2 y 1; el tercero empata con su vecino,
  así que no necesita más que él.

Ejemplo 3:
  Entrada: ratings = [1,3,4,5,2]
  Salida: 11
  Explicación: repartes 1, 2, 3, 4 y 1.

Restricciones:
  n == ratings.length
  1 <= n <= 2 * 10^4
  0 <= ratings[i] <= 2 * 10^4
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
mvn -q -pl 03-arrays/10-min-rewards test
```

---

© PotentialX — https://potentialx.tech
