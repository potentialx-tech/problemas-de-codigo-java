# Node Depths

Binary Trees 01 - Node Depths · Nivel: Fácil

```text
Dada la raíz de un árbol binario, regresa su profundidad máxima: la
cantidad de nodos en el camino más largo que baja desde la raíz
hasta la hoja más lejana. Un árbol vacío tiene profundidad cero.

Ejemplo 1:  root = [3,9,20,null,null,15,7]   ->  3
Ejemplo 2:  root = [1,null,2]                ->  2

Restricciones:
  El número de nodos está en el rango [0, 10^4]
  -100 <= Node.val <= 100
```

## Archivos

- [`Solution.java`](Solution.java)
- [`SolutionTest.java`](SolutionTest.java)
- [`TreeNode.java`](TreeNode.java)

## Cómo correrlo

```bash
# el main del video
javac -d out Solution.java TreeNode.java
java -cp out Solution

# las pruebas (desde la raíz del repo)
mvn -q -pl 11-binary-trees/01-node-depths test
```

---

© PotentialX — https://potentialx.tech
