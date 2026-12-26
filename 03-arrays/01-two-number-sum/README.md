# Two Number Sum

Arrays 01 - Two Number Sum · Nivel: Fácil

```text
Dado un arreglo de enteros nums y un entero target, regresa los
índices de los dos números que sumados dan target. Hay exactamente
una solución y no puedes usar el mismo elemento dos veces.

Ejemplo 1:  nums = [2,7,11,15], target = 9   ->  [0,1]
Ejemplo 2:  nums = [3,2,4], target = 6       ->  [1,2]
Ejemplo 3:  nums = [3,3], target = 6         ->  [0,1]

Restricciones:
  2 <= nums.length <= 10^4
  -10^9 <= nums[i] <= 10^9,  -10^9 <= target <= 10^9
  Solo existe una respuesta válida.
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
mvn -q -pl 03-arrays/01-two-number-sum test
```

---

© PotentialX — https://potentialx.tech
