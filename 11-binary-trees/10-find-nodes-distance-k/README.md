# Find Nodes Distance K

Binary Trees 10 - Find Nodes Distance K · Nivel: Difícil

```text
Te dan la raíz de un árbol binario, un nodo objetivo (target) y un
entero k. Regresa los valores de todos los nodos que están exactamente
a k aristas del objetivo, en cualquier orden. Puedes moverte hacia los
hijos y también hacia el padre.

Ejemplo 1:  root = [3,5,1,6,2,0,8,null,null,7,4], target = 5, k = 2
            ->  [7,4,1]
  El 7 y el 4 están dos niveles abajo del 5; al 1 se llega subiendo
  al 3 y bajando a su derecha.
Ejemplo 2:  root = [1], target = 1, k = 3  ->  []

Restricciones:
  1 <= número de nodos <= 500
  0 <= Node.val <= 500, todos distintos
  target es un nodo del árbol
  0 <= k <= 1000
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
mvn -q -pl 11-binary-trees/10-find-nodes-distance-k test
```

---

© PotentialX — https://potentialx.tech
