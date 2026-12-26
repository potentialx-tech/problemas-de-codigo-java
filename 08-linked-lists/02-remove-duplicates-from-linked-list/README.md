# Remove Duplicates From Linked List

Linked Lists 02 - Remove Duplicates From Linked List · Nivel: Fácil

```text
Recibes la cabeza `head` de una lista ligada ordenada de menor a mayor.
Quita los nodos repetidos para que cada valor aparezca una sola vez y
regresa la lista resultante, que debe seguir ordenada.

Ejemplo 1:  head = [1,1,2]      ->  [1,2]
  El segundo 1 sobra.
Ejemplo 2:  head = [1,1,2,3,3]  ->  [1,2,3]
  Sobran un 1 y un 3.

Restricciones:
  El número de nodos está en el rango [0, 300].
  -100 <= Node.val <= 100
  La lista está ordenada de forma ascendente.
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
mvn -q -pl 08-linked-lists/02-remove-duplicates-from-linked-list test
```

---

© PotentialX — https://potentialx.tech
