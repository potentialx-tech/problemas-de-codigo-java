# Merge Sort

Sorting 08 - Merge Sort · Nivel: Muy difícil

```text
Recibes un arreglo de enteros nums. Ordénalo de menor a mayor y
regrésalo. Hazlo con Merge Sort, sin usar los métodos de ordenamiento
de Java.
El tiempo debe ser O(n log n) en cualquier caso.

Ejemplo 1:
  Entrada: nums = [5,2,3,1]
  Salida:  [1,2,3,5]
  Explicación: el 5 pasa al final y el 1 al principio.

Ejemplo 2:
  Entrada: nums = [5,1,1,2,0,0]
  Salida:  [0,0,1,1,2,5]
  Explicación: los valores repetidos quedan juntos.

Restricciones:
  1 <= nums.length <= 5 * 10^4
  -5 * 10^4 <= nums[i] <= 5 * 10^4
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
mvn -q -pl 06-sorting/08-merge-sort test
```

---

© PotentialX — https://potentialx.tech
