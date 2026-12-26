# Merging Linked Lists

Linked Lists 05 - Merging Linked Lists · Nivel: Medio

```text
Recibes las cabezas `headA` y `headB` de dos listas ligadas. A partir de
cierto nodo, las dos listas pueden compartir los mismos nodos hasta el
final. Regresa el primer nodo compartido, o `null` si no comparten
ninguno. Las listas no tienen ciclos y no debes modificarlas.

Ejemplo 1:  A = [4,1,8,4,5], B = [5,6,1,8,4,5]  ->  nodo con valor 8
  Las dos listas comparten los nodos 8 -> 4 -> 5.
Ejemplo 2:  A = [1,9,1,2,4], B = [3,2,4]  ->  nodo con valor 2
Ejemplo 3:  A = [2,6,4], B = [1,5]  ->  null
  No comparten ningún nodo.

Restricciones:
  1 <= largo de A, largo de B <= 3 * 10^4
  1 <= Node.val <= 10^5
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
mvn -q -pl 08-linked-lists/05-merging-linked-lists test
```

---

© PotentialX — https://potentialx.tech
