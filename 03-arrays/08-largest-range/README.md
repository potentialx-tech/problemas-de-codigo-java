# Largest Range

Arrays 08 - Largest Range · Nivel: Difícil

```text
Recibes un arreglo de enteros nums sin ordenar. Regresa el largo de
la secuencia más larga de enteros consecutivos (de uno en uno, sin
huecos) que se puede formar con sus valores, sin importar en qué
posición estén. Tu algoritmo debe correr en O(n).

Ejemplo 1:  nums = [100,4,200,1,3,2]        ->  4
Ejemplo 2:  nums = [0,3,7,2,5,8,4,6,0,1]    ->  9
Ejemplo 3:  nums = [1,0,1,2]                ->  3

Restricciones:
  0 <= nums.length <= 10^5
  -10^9 <= nums[i] <= 10^9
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
mvn -q -pl 03-arrays/08-largest-range test
```

---

© PotentialX — https://potentialx.tech
