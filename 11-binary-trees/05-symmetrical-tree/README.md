# Symmetrical Tree

Binary Trees 05 - Symmetrical Tree · Nivel: Medio

```text
Te dan la raíz de un árbol binario. Di si el árbol es simétrico, es
decir, si su lado izquierdo es el reflejo exacto de su lado derecho,
tanto en forma como en valores.

Ejemplo 1:
  Entrada: root = [1,2,2,3,4,4,3]
  Salida: true
  Explicación: cada lado es el espejo del otro.

Ejemplo 2:
  Entrada: root = [1,2,2,null,3,null,3]
  Salida: false
  Explicación: los dos 3 cuelgan a la derecha; en un espejo, uno de
  ellos estaría a la izquierda.

Restricciones:
  El número de nodos está en el rango [1, 1000].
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
mvn -q -pl 11-binary-trees/05-symmetrical-tree test
```

---

© PotentialX — https://potentialx.tech
