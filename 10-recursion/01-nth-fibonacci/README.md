# Nth Fibonacci

Recursion 01 - Nth Fibonacci · Nivel: Fácil

```text
La sucesión de Fibonacci arranca con 0 y 1, y cada término que sigue es la
suma de los dos anteriores. Dado n, regresa el término F(n).

Ejemplo 1:  n = 2  ->  1
  F(2) = F(1) + F(0) = 1 + 0.
Ejemplo 2:  n = 3  ->  2
  F(3) = F(2) + F(1) = 1 + 1.
Ejemplo 3:  n = 4  ->  3
  F(4) = F(3) + F(2) = 2 + 1.

Restricciones:
  0 <= n <= 30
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
mvn -q -pl 10-recursion/01-nth-fibonacci test
```

---

© PotentialX — https://potentialx.tech
