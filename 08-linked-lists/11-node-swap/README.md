# Node Swap

Linked Lists 11 - Node Swap · Nivel: Muy difícil

```text
Recibes la cabeza head de una lista ligada. Intercambia cada par de
nodos vecinos (el 1.º con el 2.º, el 3.º con el 4.º, etc.) y regresa la
nueva cabeza. Debes mover los nodos, no cambiar sus valores. Si queda un
nodo sin pareja al final, se queda en su lugar.

Ejemplo 1:  head = [1,2,3,4]  ->  [2,1,4,3]
Ejemplo 2:  head = [1]        ->  [1]
  Un solo nodo no tiene pareja.
Ejemplo 3:  head = [1,2,3]    ->  [2,1,3]

Restricciones:
  El número de nodos está en el rango [0, 100].
  0 <= Node.val <= 100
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
mvn -q -pl 08-linked-lists/11-node-swap test
```

---

© PotentialX — https://potentialx.tech
