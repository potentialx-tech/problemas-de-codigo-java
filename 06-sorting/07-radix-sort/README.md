# Radix Sort

Sorting 07 - Radix Sort · Nivel: Difícil

```text
Recibes un arreglo de enteros no negativos nums. Si lo ordenaras,
¿cuál sería la diferencia más grande entre dos números que quedan
juntos? Regrésala. Si el arreglo tiene menos de dos números, regresa 0.
El tiempo y la memoria extra deben ser lineales.

Ejemplo 1:
  Entrada: nums = [3,6,9,1]
  Salida:  3
  Explicación: ordenado queda [1,3,6,9]; las diferencias son 2, 3 y 3.

Ejemplo 2:
  Entrada: nums = [10]
  Salida:  0
  Explicación: con un solo número no hay vecinos.

Restricciones:
  1 <= nums.length <= 10^5
  0 <= nums[i] <= 10^9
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
mvn -q -pl 06-sorting/07-radix-sort test
```

---

© PotentialX — https://potentialx.tech
