# Best Time to Buy and Sell Stock

Greedy Algorithms 04 - Best Time to Buy and Sell Stock · Nivel: Fácil

```text
Cada número de prices es el precio de una acción en un día. Elige
un día para comprar y otro día posterior para vender. Regresa la
mayor ganancia posible, o 0 si no se puede ganar nada.

Ejemplo 1:  prices = [7,1,5,3,6,4]   ->  5
Ejemplo 2:  prices = [7,6,4,3,1]     ->  0

Restricciones:
  1 <= prices.length <= 10^5
  0 <= prices[i] <= 10^4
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
mvn -q -pl 14-greedy-algorithms/04-best-time-to-buy-and-sell-stock test
```

---

© PotentialX — https://potentialx.tech
