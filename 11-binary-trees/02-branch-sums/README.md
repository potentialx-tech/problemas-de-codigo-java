# Branch Sums

Binary Trees 02 - Branch Sums · Nivel: Fácil

```text
Te dan la raíz de un árbol binario. Regresa todos los caminos que van
de la raíz a una hoja, en cualquier orden. Cada camino se escribe con
los valores de sus nodos unidos por "->". Una hoja es un nodo sin hijos.

Ejemplo 1:
  Entrada: root = [1,2,3,null,5]
  Salida: ["1->2->5","1->3"]
  Explicación: las hojas son el 5 y el 3; hay un camino a cada una.

Ejemplo 2:
  Entrada: root = [1]
  Salida: ["1"]
  Explicación: la raíz sola ya es una hoja.

Restricciones:
  El número de nodos está en el rango [1, 100].
  -100 <= Node.val <= 100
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
mvn -q -pl 11-binary-trees/02-branch-sums test
```

---

© PotentialX — https://potentialx.tech
