# Minimum Waiting Time

Greedy Algorithms 03 - Minimum Waiting Time · Nivel: Fácil

```text
Tienes un arreglo de enteros positivos: la duración de cada consulta que
hay que ejecutar, una a la vez y en el orden que tú elijas. El tiempo de
espera de una consulta es la suma de las duraciones de las que se ejecutan
antes que ella. Regresa la mínima suma posible de los tiempos de espera.

Ejemplo 1:  queries = [5, 1, 3]  ->  5
  Orden 1, 3, 5: esperas 0 + 1 + (1 + 3) = 5.
Ejemplo 2:  queries = [2, 2, 7, 1]  ->  9
  Orden 1, 2, 2, 7: esperas 0 + 1 + 3 + 5 = 9.
Ejemplo 3:  queries = [4]  ->  0
  La única consulta no espera.

Restricciones:
  1 <= queries.length <= 10^5
  1 <= queries[i] <= 10^4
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
mvn -q -pl 14-greedy-algorithms/03-minimum-waiting-time test
```

---

© PotentialX — https://potentialx.tech
