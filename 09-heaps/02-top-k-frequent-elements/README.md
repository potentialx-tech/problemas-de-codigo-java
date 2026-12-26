# Top K Frequent Elements

Heaps 02 - Top K Frequent Elements · Nivel: Medio

```text
Dado un arreglo de enteros nums y un entero k, regresa los k
elementos que más veces aparecen. Puedes devolverlos en cualquier
orden. Se garantiza que la respuesta es única.

Ejemplo 1:  nums = [1,1,1,2,2,3], k = 2   ->  [1,2]
Ejemplo 2:  nums = [1], k = 1             ->  [1]

Restricciones:
  1 <= nums.length <= 10^5
  -10^4 <= nums[i] <= 10^4
  k está en el rango [1, cantidad de elementos distintos]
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
mvn -q -pl 09-heaps/02-top-k-frequent-elements test
```

---

© PotentialX — https://potentialx.tech
