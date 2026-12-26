# Search For Range

Searching 06 - Search For Range · Nivel: Difícil

```text
Recibes un arreglo de enteros nums ordenado de forma no decreciente
y un entero target. Regresa la primera y la última posición donde
aparece target. Si no aparece, regresa [-1, -1].
Tu algoritmo debe correr en O(log n).

Ejemplo 1:
  Entrada: nums = [5,7,7,8,8,10], target = 8
  Salida: [3,4]
  Explicación: el 8 aparece en los índices 3 y 4.

Ejemplo 2:
  Entrada: nums = [5,7,7,8,8,10], target = 6
  Salida: [-1,-1]
  Explicación: el 6 no aparece.

Ejemplo 3:
  Entrada: nums = [], target = 0
  Salida: [-1,-1]

Restricciones:
  0 <= nums.length <= 10^5
  -10^9 <= nums[i] <= 10^9
  nums está ordenado de forma no decreciente.
  -10^9 <= target <= 10^9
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
mvn -q -pl 05-searching/06-search-for-range test
```

---

© PotentialX — https://potentialx.tech
