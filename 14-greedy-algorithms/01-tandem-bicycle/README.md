# Tandem Bicycle

Greedy Algorithms 01 - Tandem Bicycle · Nivel: Fácil

```text
Hay n ciclistas de playera roja y n de playera azul, y cada bicicleta
tándem lleva a uno de cada color. Una tándem avanza a la velocidad del más
rápido de sus dos ciclistas. Dadas las velocidades de los dos grupos y un
booleano fastest, forma las n parejas y regresa la suma de velocidades de
todas las tándems: la máxima posible si fastest es true, y la mínima
posible si es false.

Ejemplo 1:  red = [1, 4], blue = [2, 3], fastest = true  ->  7
  (4 con 2) + (1 con 3) = 4 + 3.
Ejemplo 2:  red = [3, 6, 1], blue = [5, 2, 4], fastest = true  ->  15
  (6 con 2) + (3 con 4) + (1 con 5) = 6 + 4 + 5.
Ejemplo 3:  red = [3, 6, 1], blue = [5, 2, 4], fastest = false  ->  12
  (6 con 5) + (3 con 4) + (1 con 2) = 6 + 4 + 2.

Restricciones:
  1 <= n <= 10^5
  1 <= cada velocidad <= 10^4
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
mvn -q -pl 14-greedy-algorithms/01-tandem-bicycle test
```

---

© PotentialX — https://potentialx.tech
