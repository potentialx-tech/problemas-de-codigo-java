# Four Number Sum

Arrays 09 - Four Number Sum · Nivel: Difícil

```text
Recibes un arreglo de enteros nums y un entero target. Regresa todas
las cuartetas [nums[a], nums[b], nums[c], nums[d]] distintas, con
a, b, c y d índices diferentes, cuya suma sea igual a target. La
respuesta no puede repetir cuartetas y puede ir en cualquier orden.

Ejemplo 1:  nums = [1,0,-1,0,-2,2], target = 0
            ->  [[-2,-1,1,2],[-2,0,0,2],[-1,0,0,1]]
Ejemplo 2:  nums = [2,2,2,2,2], target = 8  ->  [[2,2,2,2]]

Restricciones:
  1 <= nums.length <= 200
  -10^9 <= nums[i] <= 10^9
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
mvn -q -pl 03-arrays/09-four-number-sum test
```

---

© PotentialX — https://potentialx.tech
