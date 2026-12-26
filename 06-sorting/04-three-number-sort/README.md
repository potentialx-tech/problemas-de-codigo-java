# Three Number Sort

Sorting 04 - Three Number Sort · Nivel: Medio

```text
El arreglo nums solo trae ceros, unos y doses, como si fueran tres
colores. Acomódalo en el mismo arreglo para que queden primero los
ceros, luego los unos y al final los doses. No uses los métodos de
ordenamiento de Java. Intenta hacerlo en una sola pasada.

Ejemplo 1:
  Entrada: nums = [2,0,2,1,1,0]
  Salida:  [0,0,1,1,2,2]
  Explicación: dos ceros, dos unos y dos doses, en ese orden.

Ejemplo 2:
  Entrada: nums = [2,0,1]
  Salida:  [0,1,2]
  Explicación: un número de cada valor.

Restricciones:
  1 <= nums.length <= 300
  nums[i] es 0, 1 o 2.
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
mvn -q -pl 06-sorting/04-three-number-sort test
```

---

© PotentialX — https://potentialx.tech
