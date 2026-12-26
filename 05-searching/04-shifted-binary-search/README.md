# Shifted Binary Search

Searching 04 - Shifted Binary Search · Nivel: Difícil

```text
Un arreglo de enteros distintos estaba ordenado de menor a mayor y
luego lo rotaron en un punto desconocido. Dado un objetivo, regresa
su índice, o -1 si no está. Debe correr en tiempo O(log n).

Ejemplo 1:  nums = [4,5,6,7,0,1,2], target = 0  ->  4
Ejemplo 2:  nums = [4,5,6,7,0,1,2], target = 3  ->  -1
Ejemplo 3:  nums = [1], target = 0              ->  -1

Restricciones:
  1 <= nums.length <= 5000
  -10^4 <= nums[i], target <= 10^4,  valores distintos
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
mvn -q -pl 05-searching/04-shifted-binary-search test
```

---

© PotentialX — https://potentialx.tech
