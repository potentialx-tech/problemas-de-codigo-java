# Right Smaller Than

Binary Search Trees 10 - Right Smaller Than · Nivel: Muy difícil

```text
Te dan un arreglo de enteros nums. Regresa una lista counts donde
counts[i] es cuántos elementos a la derecha de nums[i] son
estrictamente menores que nums[i].

Ejemplo 1:
  Entrada: nums = [5,2,6,1]
  Salida: [2,1,1,0]
  Explicación: a la derecha del 5 hay dos menores (2 y 1); a la del 2,
  uno (1); a la del 6, uno (1); a la del 1, ninguno.

Ejemplo 2:
  Entrada: nums = [-1]
  Salida: [0]

Ejemplo 3:
  Entrada: nums = [-1,-1]
  Salida: [0,0]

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
mvn -q -pl 12-binary-search-trees/10-right-smaller-than test
```

---

© PotentialX — https://potentialx.tech
