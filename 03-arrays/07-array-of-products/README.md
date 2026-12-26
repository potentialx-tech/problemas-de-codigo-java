# Array Of Products

Arrays 07 - Array Of Products · Nivel: Medio

```text
Dado un arreglo nums, regresa otro arreglo answer donde answer[i]
es el producto de todos los elementos de nums menos nums[i]. Sin
usar división y en tiempo O(n).

Ejemplo 1:  nums = [1,2,3,4]        ->  [24,12,8,6]
Ejemplo 2:  nums = [-1,1,0,-3,3]   ->  [0,0,9,0,0]

Restricciones:
  2 <= nums.length <= 10^5
  -30 <= nums[i] <= 30
  Todo producto cabe en un entero de 32 bits.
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
mvn -q -pl 03-arrays/07-array-of-products test
```

---

© PotentialX — https://potentialx.tech
