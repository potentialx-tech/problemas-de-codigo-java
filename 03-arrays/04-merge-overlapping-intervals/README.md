# Merge Overlapping Intervals

Arrays 04 - Merge Overlapping Intervals · Nivel: Medio

```text
Te dan una lista de intervalos [inicio, fin]. Junta los que se
traslapan y regresa los intervalos que quedan, sin ningún traslape.

Ejemplo 1:  intervals = [[1,3],[2,6],[8,10],[15,18]]
            ->  [[1,6],[8,10],[15,18]]
Ejemplo 2:  intervals = [[1,4],[4,5]]  ->  [[1,5]]
Ejemplo 3:  intervals = [[4,7],[1,4]]  ->  [[1,7]]

Restricciones:
  1 <= intervals.length <= 10^4,  intervals[i].length == 2
  0 <= inicio <= fin <= 10^4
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
mvn -q -pl 03-arrays/04-merge-overlapping-intervals test
```

---

© PotentialX — https://potentialx.tech
