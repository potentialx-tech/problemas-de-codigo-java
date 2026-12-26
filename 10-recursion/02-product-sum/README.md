# Product Sum

Recursion 02 - Product Sum · Nivel: Fácil

```text
Recibes un arreglo "especial": cada elemento es un entero u otro arreglo
especial. Su suma producto es la suma de sus elementos, donde cada arreglo
anidado aporta su propia suma producto multiplicada por su profundidad. El
arreglo de afuera tiene profundidad 1, uno dentro de él tiene 2, y así.

Ejemplo 1:  [1, [2, 3], 4]  ->  15
  1 + 4 + 2 * (2 + 3) = 15.
Ejemplo 2:  [[1, [2]], 3]  ->  17
  3 + 2 * (1 + 3 * 2) = 17.
Ejemplo 3:  [2, [-1, [4]], 3]  ->  27
  2 + 3 + 2 * (-1 + 3 * 4) = 27.

Restricciones:
  0 <= número total de enteros <= 10^4
  -100 <= cada entero <= 100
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
mvn -q -pl 10-recursion/02-product-sum test
```

---

© PotentialX — https://potentialx.tech
