# Quickselect

Searching 05 - Quickselect · Nivel: Difícil

```text
Recibes un arreglo de enteros nums y un entero k. Regresa el k-ésimo
elemento más grande del arreglo, es decir, el que quedaría en el
lugar k si lo ordenaras de mayor a menor. Los repetidos cuentan.
Intenta resolverlo sin ordenar el arreglo completo.

Ejemplo 1:
  Entrada: nums = [3,2,1,5,6,4], k = 2
  Salida: 5
  Explicación: de mayor a menor: 6, 5, 4, 3, 2, 1.

Ejemplo 2:
  Entrada: nums = [3,2,3,1,2,4,5,5,6], k = 4
  Salida: 4
  Explicación: de mayor a menor: 6, 5, 5, 4, ...

Restricciones:
  1 <= k <= nums.length <= 10^5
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
mvn -q -pl 05-searching/05-quickselect test
```

---

© PotentialX — https://potentialx.tech
