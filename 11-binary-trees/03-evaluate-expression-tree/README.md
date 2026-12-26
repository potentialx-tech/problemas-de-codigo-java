# Evaluate Expression Tree

Binary Trees 03 - Evaluate Expression Tree · Nivel: Fácil

```text
Te dan la raíz de un árbol binario lleno (cada nodo tiene cero o dos
hijos) que representa una expresión lógica:
  - Una hoja vale 0 (falso) o 1 (verdadero).
  - Un nodo interno vale 2 (OR) o 3 (AND) y aplica esa operación a los
    resultados de sus dos hijos.
Regresa el resultado de evaluar la raíz.

Ejemplo 1:
  Entrada: root = [2,1,3,null,null,0,1]
  Salida: true
  Explicación: el AND da falso AND verdadero = falso; luego el OR da
  verdadero OR falso = verdadero.

Ejemplo 2:
  Entrada: root = [0]
  Salida: false
  Explicación: la raíz es una hoja con valor falso.

Restricciones:
  El número de nodos está en el rango [1, 1000].
  0 <= Node.val <= 3
  Cada nodo tiene 0 o 2 hijos.
  Las hojas valen 0 o 1; los nodos internos valen 2 o 3.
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
mvn -q -pl 11-binary-trees/03-evaluate-expression-tree test
```

---

© PotentialX — https://potentialx.tech
