# Kadane's Algorithm

Dynamic Programming 03 - Kadane's Algorithm · Nivel: Medio

```text
Dado un arreglo de enteros nums, encuentra el tramo continuo (al
menos un elemento) cuya suma sea la mayor y regresa esa suma.

Ejemplo 1:  nums = [-2,1,-3,4,-1,2,1,-5,4]   ->  6
Ejemplo 2:  nums = [1]                       ->  1
Ejemplo 3:  nums = [5,4,-1,7,8]              ->  23

Restricciones:
  1 <= nums.length <= 10^5
  -10^4 <= nums[i] <= 10^4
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
mvn -q -pl 15-dynamic-programming/03-kadanes-algorithm test
```

---

© PotentialX — https://potentialx.tech
