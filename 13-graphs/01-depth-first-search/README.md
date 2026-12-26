# Depth-first Search

Graphs 01 - Depth-first Search · Nivel: Fácil

```text
Recibes la raíz de un árbol donde cada nodo puede tener cualquier
número de hijos. Regresa los valores de sus nodos en preorden: primero
el nodo, después cada uno de sus hijos, de izquierda a derecha, con
todo su subárbol completo antes de pasar al siguiente hijo.

El árbol llega por niveles; cada grupo de hijos termina con un null.

Ejemplo 1:  root = [1,null,3,2,4,null,5,6]
            ->  [1,3,5,6,2,4]
  Explicación: el 1 tiene hijos 3, 2 y 4; el 3 tiene hijos 5 y 6.

Ejemplo 2:  root = [1,null,2,3,4,5,null,null,6,7,null,8,null,9,10,
                    null,null,11,null,12,null,13,null,null,14]
            ->  [1,2,3,6,7,11,14,4,8,12,5,9,13,10]

Restricciones:
  El número de nodos está en el rango [0, 10^4].
  0 <= Node.val <= 10^4
  La altura del árbol es como máximo 1000.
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
mvn -q -pl 13-graphs/01-depth-first-search test
```

---

© PotentialX — https://potentialx.tech
