# Continuous Median

Heaps 03 - Continuous Median · Nivel: Difícil

```text
Diseña la clase MedianFinder, que recibe enteros uno por uno y en
cualquier momento puede dar la mediana de todos los recibidos. La
mediana es el valor central de la lista ordenada; si la cantidad es par,
es el promedio de los dos centrales.

- void addNum(int num) agrega un número.
- double findMedian() regresa la mediana actual.

Ejemplo 1:  addNum(1), addNum(2), findMedian(), addNum(3), findMedian()
  ->  1.5, 2.0
  Con [1,2] la mediana es (1 + 2) / 2; con [1,2,3] es 2.
Ejemplo 2:  addNum(5), addNum(15), addNum(1), addNum(3), con findMedian()
  después de cada uno  ->  5.0, 10.0, 5.0, 4.0

Restricciones:
  -10^5 <= num <= 10^5
  Siempre hay al menos un número antes de llamar a findMedian.
  Hay a lo mucho 5 * 10^4 llamadas en total.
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
mvn -q -pl 09-heaps/03-continuous-median test
```

---

© PotentialX — https://potentialx.tech
