# Min Max Stack Construction

Stacks 02 - Min Max Stack Construction · Nivel: Medio

```text
Diseña una pila MinStack con estas operaciones, todas en tiempo O(1):
  push(val): mete val en la pila.
  pop():     quita el elemento de arriba.
  top():     regresa el elemento de arriba.
  getMin():  regresa el valor más chico de toda la pila.

Ejemplo 1:
  Operaciones: push(-2), push(0), push(-3), getMin(), pop(), top(),
               getMin()
  Salida:      -3, 0, -2
  Explicación: con -2, 0 y -3 el mínimo es -3; al sacar el -3 queda
  0 arriba y el mínimo vuelve a ser -2.

Restricciones:
  -2^31 <= val <= 2^31 - 1
  pop, top y getMin solo se llaman con la pila no vacía.
  Hay a lo más 3 * 10^4 llamadas en total.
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
mvn -q -pl 07-stacks/02-min-max-stack-construction test
```

---

© PotentialX — https://potentialx.tech
