# Sort K Sorted Array

Heaps 05 - Sort K Sorted Array · Nivel: Difícil

```text
Recibes un arreglo arr y un entero k. Cada elemento de arr está a
lo mucho a k posiciones del lugar que le tocaría en el arreglo
ordenado. Ordena arr de menor a mayor, en su lugar.

Ejemplo 1:  arr = [6,5,3,2,8,10,9], k = 3  ->  [2,3,5,6,8,9,10]
  El 2 está en el índice 3 y le toca el 0: tres lugares de distancia.
Ejemplo 2:  arr = [1,4,5,2,3,6,7,8,9,10], k = 2  ->  [1,2,3,4,5,6,7,8,9,10]

Restricciones:
  1 <= arr.length <= 10^6
  0 <= k < arr.length
  1 <= arr[i] <= 10^6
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
mvn -q -pl 09-heaps/05-sort-k-sorted-array test
```

---

© PotentialX — https://potentialx.tech
