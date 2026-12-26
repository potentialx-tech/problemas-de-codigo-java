# Sort Stack

Stacks 05 - Sort Stack · Nivel: Medio

```text
Recibes una pila de enteros. Ordénala para que el más grande quede en
el tope y el más chico en el fondo. Solo puedes usar las operaciones de
la pila (push, pop, peek, isEmpty) y recursión: no copies los datos a
un arreglo ni a otra estructura.

Ejemplo 1:
  Entrada: pila = [3,1,4,2]   (del fondo al tope)
  Salida:  [1,2,3,4]
  Explicación: el 4 termina en el tope.

Ejemplo 2:
  Entrada: pila = [41,3,32,2,11]
  Salida:  [2,3,11,32,41]
  Explicación: el 2 termina en el fondo y el 41 en el tope.

Restricciones:
  1 <= tamaño de la pila <= 100
  -10^9 <= valor <= 10^9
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
mvn -q -pl 07-stacks/05-sort-stack test
```

---

© PotentialX — https://potentialx.tech
