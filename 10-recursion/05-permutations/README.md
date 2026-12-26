# Permutations

Recursion 05 - Permutations · Nivel: Medio

```text
Dado un arreglo nums de enteros distintos, regresa todas sus
permutaciones: todas las formas de ordenar sus elementos. El orden de la
respuesta no importa.

Ejemplo 1:  nums = [1, 2, 3]
  ->  [[1,2,3], [1,3,2], [2,1,3], [2,3,1], [3,1,2], [3,2,1]]
  3 * 2 * 1 = 6 permutaciones.
Ejemplo 2:  nums = [0, 1]  ->  [[0,1], [1,0]]
Ejemplo 3:  nums = [1]  ->  [[1]]

Restricciones:
  1 <= nums.length <= 6
  -10 <= nums[i] <= 10
  Todos los enteros de nums son distintos.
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
mvn -q -pl 10-recursion/05-permutations test
```

---

© PotentialX — https://potentialx.tech
