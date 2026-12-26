# Remove Kth Node From End

Linked Lists 04 - Remove Kth Node From End · Nivel: Medio

```text
Recibes la cabeza `head` de una lista ligada y un entero `n`. Borra el
nodo que ocupa el lugar `n` contando desde el final y regresa la cabeza
de la lista.

Ejemplo 1:  head = [1,2,3,4,5], n = 2  ->  [1,2,3,5]
  El segundo desde el final es el 4.
Ejemplo 2:  head = [1], n = 1  ->  []
  Se borra el único nodo.
Ejemplo 3:  head = [1,2], n = 1  ->  [1]

Restricciones:
  El número de nodos es sz, con 1 <= sz <= 30.
  0 <= Node.val <= 100
  1 <= n <= sz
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
mvn -q -pl 08-linked-lists/04-remove-kth-node-from-end test
```

---

© PotentialX — https://potentialx.tech
