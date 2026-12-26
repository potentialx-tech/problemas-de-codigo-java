# Binary Search

Searching 01 - Binary Search · Nivel: Fácil

```text
Recibes un arreglo de enteros nums, ordenado de menor a mayor y sin
repetidos, y un entero target. Regresa el índice donde está target,
o -1 si no está. Tu algoritmo debe correr en O(log n).

Ejemplo 1:
  Entrada: nums = [-1,0,3,5,9,12], target = 9
  Salida: 4
  Explicación: el 9 está en el índice 4.

Ejemplo 2:
  Entrada: nums = [-1,0,3,5,9,12], target = 2
  Salida: -1
  Explicación: el 2 no aparece en nums.

Restricciones:
  1 <= nums.length <= 10^4
  -10^4 < nums[i], target < 10^4
  Todos los valores de nums son distintos.
  nums está ordenado de forma ascendente.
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
mvn -q -pl 05-searching/01-binary-search test
```

---

© PotentialX — https://potentialx.tech
