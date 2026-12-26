# Min Heap Construction

Heaps 01 - Min Heap Construction · Nivel: Medio

```text
Diseña la clase KthLargest, que recibe números uno por uno y siempre
sabe cuál es el k-ésimo más grande de todos los que ha visto (contando
repetidos). Construye tú el heap; no uses PriorityQueue.

- KthLargest(int k, int[] nums) arranca con k y los números iniciales.
- int add(int val) agrega val y regresa el k-ésimo más grande actual.

Ejemplo 1:  k = 3, nums = [4,5,8,2]
  add(3), add(5), add(10), add(9), add(4)  ->  4, 5, 5, 8, 8
  Tras add(3) los tres mayores son 8, 5, 4: el tercero es 4.
Ejemplo 2:  k = 4, nums = [7,7,7,7,8,3]
  add(2), add(10), add(9), add(9)  ->  7, 7, 7, 8

Restricciones:
  0 <= nums.length <= 10^4
  1 <= k <= nums.length + 1
  -10^4 <= nums[i], val <= 10^4
  Se llama a add a lo mucho 10^4 veces.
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
mvn -q -pl 09-heaps/01-min-heap-construction test
```

---

© PotentialX — https://potentialx.tech
