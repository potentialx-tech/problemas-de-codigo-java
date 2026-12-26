# Min Number Of Coins For Change

Dynamic Programming 02 - Min Number Of Coins For Change · Nivel: Medio

```text
Tienes monedas de distintas denominaciones (de cada una, todas las
que quieras) y un monto. Regresa el mínimo de monedas que suman
exactamente ese monto, o -1 si no se puede.

Ejemplo 1:  coins = [1,2,5], amount = 11   ->  3
Ejemplo 2:  coins = [2], amount = 3        ->  -1
Ejemplo 3:  coins = [1], amount = 0        ->  0

Restricciones:
  1 <= coins.length <= 12
  1 <= coins[i] <= 2^31 - 1
  0 <= amount <= 10^4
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
mvn -q -pl 15-dynamic-programming/02-min-number-of-coins-for-change test
```

---

© PotentialX — https://potentialx.tech
