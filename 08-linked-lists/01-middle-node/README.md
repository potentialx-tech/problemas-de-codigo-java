# Middle Node

Linked Lists 01 - Middle Node · Nivel: Fácil

```text
Recibes la cabeza `head` de una lista ligada simple. Regresa el nodo que
está a la mitad de la lista. Si hay dos nodos centrales, regresa el
segundo.

Ejemplo 1:  head = [1,2,3,4,5]    ->  [3,4,5]
  El nodo central es el 3.
Ejemplo 2:  head = [1,2,3,4,5,6]  ->  [4,5,6]
  Hay dos centrales, el 3 y el 4; se regresa el segundo.

Restricciones:
  El número de nodos está en el rango [1, 100].
  1 <= Node.val <= 100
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
mvn -q -pl 08-linked-lists/01-middle-node test
```

---

© PotentialX — https://potentialx.tech
