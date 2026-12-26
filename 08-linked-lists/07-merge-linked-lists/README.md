# Merge Linked Lists

Linked Lists 07 - Merge Linked Lists · Nivel: Difícil

```text
Recibes las cabezas list1 y list2 de dos listas ligadas, cada una
ordenada de menor a mayor. Únelas en una sola lista ordenada,
reutilizando sus nodos, y regresa la cabeza de la lista unida.

Ejemplo 1:  list1 = [1,2,4], list2 = [1,3,4]  ->  [1,1,2,3,4,4]
Ejemplo 2:  list1 = [], list2 = []  ->  []
Ejemplo 3:  list1 = [], list2 = [0]  ->  [0]

Restricciones:
  El número de nodos de cada lista está en el rango [0, 50].
  -100 <= Node.val <= 100
  Las dos listas están ordenadas de forma ascendente.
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
mvn -q -pl 08-linked-lists/07-merge-linked-lists test
```

---

© PotentialX — https://potentialx.tech
