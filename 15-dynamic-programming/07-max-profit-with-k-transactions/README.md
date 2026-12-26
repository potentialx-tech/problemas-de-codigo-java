# Max Profit With K Transactions

Dynamic Programming 07 - Max Profit With K Transactions · Nivel: Muy difícil

```text
Recibes un entero k y un arreglo prices, donde prices[i] es el precio
de una acción el día i. Regresa la mayor ganancia que puedes obtener
haciendo como máximo k transacciones. Una transacción es comprar y
luego vender. Solo puedes tener una acción a la vez: antes de volver
a comprar, tienes que haber vendido.

Ejemplo 1:  k = 2, prices = [2,4,1]  ->  2
  Explicación: compra a 2 y vende a 4.

Ejemplo 2:  k = 2, prices = [3,2,6,5,0,3]  ->  7
  Explicación: compra a 2 y vende a 6 (gana 4); compra a 0 y vende
  a 3 (gana 3). Total: 7.

Restricciones:
  1 <= k <= 100
  1 <= prices.length <= 1000
  0 <= prices[i] <= 1000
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
mvn -q -pl 15-dynamic-programming/07-max-profit-with-k-transactions test
```

---

© PotentialX — https://potentialx.tech
