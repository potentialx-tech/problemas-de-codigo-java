# Sorted Squared Array

Arrays 02 - Sorted Squared Array · Nivel: Fácil

```text
Recibes un arreglo de enteros nums, ordenado de menor a mayor, que
puede traer negativos. Regresa un arreglo nuevo con el cuadrado de
cada número, también ordenado de menor a mayor.

Ejemplo 1:  nums = [-4,-1,0,3,10]  ->  [0,1,9,16,100]
Ejemplo 2:  nums = [-7,-3,2,3,11]  ->  [4,9,9,49,121]

Restricciones:
  1 <= nums.length <= 10^4
  -10^4 <= nums[i] <= 10^4
  nums está ordenado de forma no decreciente.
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
mvn -q -pl 03-arrays/02-sorted-squared-array test
```

---

© PotentialX — https://potentialx.tech
