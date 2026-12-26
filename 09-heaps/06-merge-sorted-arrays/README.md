# Merge Sorted Arrays

Heaps 06 - Merge Sorted Arrays · Nivel: Muy difícil

```text
Recibes un arreglo lists con k listas ligadas, cada una ordenada de
menor a mayor. Únelas todas en una sola lista ordenada y regresa su
cabeza.

Ejemplo 1:  lists = [[1,4,5],[1,3,4],[2,6]]  ->  [1,1,2,3,4,4,5,6]
  Al juntar las tres listas en orden sale 1,1,2,3,4,4,5,6.
Ejemplo 2:  lists = []    ->  []
Ejemplo 3:  lists = [[]]  ->  []

Restricciones:
  k == lists.length
  0 <= k <= 10^4
  0 <= lists[i].length <= 500
  -10^4 <= lists[i][j] <= 10^4
  Cada lists[i] está ordenada de forma ascendente.
  La suma de todos los largos no pasa de 10^4.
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
mvn -q -pl 09-heaps/06-merge-sorted-arrays test
```

---

© PotentialX — https://potentialx.tech
