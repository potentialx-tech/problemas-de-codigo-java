# Linked List Palindrome

Linked Lists 10 - Linked List Palindrome · Nivel: Muy difícil

```text
Recibes la cabeza head de una lista ligada. Regresa true si sus
valores se leen igual de principio a fin que de fin a principio, y
false en caso contrario. Intenta hacerlo en O(n) de tiempo y O(1) de
memoria extra.

Ejemplo 1:  head = [1,2,2,1]    ->  true
Ejemplo 2:  head = [1,2]        ->  false
Ejemplo 3:  head = [1,2,3,2,1]  ->  true
  Con largo impar, el 3 del centro no estorba.

Restricciones:
  El número de nodos está en el rango [1, 10^5].
  0 <= Node.val <= 9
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
mvn -q -pl 08-linked-lists/10-linked-list-palindrome test
```

---

© PotentialX — https://potentialx.tech
