# Optimal Freelancing

Greedy Algorithms 02 - Optimal Freelancing · Nivel: Fácil

```text
Eres freelancer y tienes 7 días para trabajar, a partir de hoy. Cada
trabajo dura un día completo y se describe como [deadline, payment]: debe
terminarse a más tardar el día deadline (hoy es el día 1) y paga payment.
Solo puedes hacer un trabajo por día. Regresa lo máximo que puedes ganar
esta semana.

Ejemplo 1:  jobs = [[1, 5], [1, 3], [2, 4]]  ->  9
  Día 1 el de 5, día 2 el de 4. El de 3 no cabe.
Ejemplo 2:  jobs = [[2, 10], [2, 8], [1, 9], [3, 1]]  ->  20
  Día 1 el de 9, día 2 el de 10, día 3 el de 1.
Ejemplo 3:  jobs = [[10, 1], [10, 2], [10, 3], [10, 4],
                    [10, 5], [10, 6], [10, 7], [10, 8]]  ->  35
  Solo hay 7 días: se queda fuera el que paga 1.

Restricciones:
  0 <= jobs.length <= 10^5
  1 <= deadline <= 10^5
  1 <= payment <= 10^4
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
mvn -q -pl 14-greedy-algorithms/02-optimal-freelancing test
```

---

© PotentialX — https://potentialx.tech
