# Laptop Rentals

Heaps 04 - Laptop Rentals · Nivel: Difícil

```text
Recibes un arreglo intervals donde intervals[i] = [inicio, fin] es el
horario de una reunión. Regresa el número mínimo de salas necesarias
para que todas las reuniones se lleven a cabo. Una sala que se libera a
la hora t puede usarse por una reunión que empieza a la hora t.

Ejemplo 1:  intervals = [[0,30],[5,10],[15,20]]  ->  2
  [5,10] y [15,20] pueden compartir sala; [0,30] necesita la suya.
Ejemplo 2:  intervals = [[7,10],[2,4]]  ->  1
Ejemplo 3:  intervals = [[1,5],[2,6],[3,7],[5,8]]  ->  3
  [5,8] usa la sala que libera [1,5].

Restricciones:
  1 <= intervals.length <= 10^4
  0 <= inicio < fin <= 10^6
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
mvn -q -pl 09-heaps/04-laptop-rentals test
```

---

© PotentialX — https://potentialx.tech
