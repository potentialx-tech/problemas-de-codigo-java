# Right Sibling Tree

Binary Trees 11 - Right Sibling Tree · Nivel: Muy difícil

```text
Te dan un árbol binario perfecto: todas las hojas están en el mismo
nivel y cada nodo interno tiene dos hijos. Además de left y right, cada
nodo tiene un apuntador next, que al inicio vale null. Haz que el next
de cada nodo apunte al nodo que está a su derecha en el mismo nivel. Si
no hay ninguno, next se queda en null.

Ejemplo 1:
  Entrada: root = [1,2,3,4,5,6,7]
  Salida: [1,#,2,3,#,4,5,6,7,#]
  Explicación: la salida recorre cada nivel siguiendo next; # marca
  el final de un nivel.

Ejemplo 2:
  Entrada: root = []
  Salida: []

Restricciones:
  El número de nodos está en el rango [0, 2^12 - 1].
  -1000 <= Node.val <= 1000

Reto: usa solo espacio extra constante.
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
mvn -q -pl 11-binary-trees/11-right-sibling-tree test
```

---

© PotentialX — https://potentialx.tech
