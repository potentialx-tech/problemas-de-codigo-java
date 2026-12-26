# Find Three Largest Numbers

Searching 02 - Find Three Largest Numbers · Nivel: Fácil

```text
Recibes un arreglo de enteros nums. Regresa el tercer valor más
grande entre los valores distintos del arreglo. Si no hay tres
valores distintos, regresa el más grande.

Ejemplo 1:
  Entrada: nums = [3,2,1]
  Salida: 1
  Explicación: los distintos son 3, 2 y 1; el tercero es 1.

Ejemplo 2:
  Entrada: nums = [1,2]
  Salida: 2
  Explicación: solo hay dos valores distintos; regresa el mayor.

Ejemplo 3:
  Entrada: nums = [2,2,3,1]
  Salida: 1
  Explicación: el 2 repetido cuenta una sola vez: 3, 2 y 1.

Restricciones:
  1 <= nums.length <= 10^4
  -2^31 <= nums[i] <= 2^31 - 1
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
mvn -q -pl 05-searching/02-find-three-largest-numbers test
```

---

© PotentialX — https://potentialx.tech
