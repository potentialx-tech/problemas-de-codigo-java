# Count Inversions

Sorting 09 - Count Inversions · Nivel: Muy difícil

```text
Recibes un arreglo de enteros nums. Cuenta las parejas de posiciones
(i, j) con i < j en las que nums[i] es más del doble de nums[j], es
decir, nums[i] > 2 * nums[j].

Ejemplo 1:
  Entrada: nums = [1,3,2,3,1]
  Salida:  2
  Explicación: cada 3 forma pareja con el 1 del final.

Ejemplo 2:
  Entrada: nums = [2,4,3,5,1]
  Salida:  3
  Explicación: el 4, el 3 y el 5 forman pareja con el 1 del final.

Restricciones:
  1 <= nums.length <= 5 * 10^4
  -2^31 <= nums[i] <= 2^31 - 1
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
mvn -q -pl 06-sorting/09-count-inversions test
```

---

© PotentialX — https://potentialx.tech
