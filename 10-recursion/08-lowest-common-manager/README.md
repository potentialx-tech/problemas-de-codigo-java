# Lowest Common Manager

Recursion 08 - Lowest Common Manager · Nivel: Difícil

```text
Una empresa se describe como un árbol: cada persona tiene una lista de
reportes directos, y en la raíz está el director general. Dadas la raíz y
dos personas de la empresa, regresa su gerente común más bajo: la persona
más alejada de la raíz que tiene a las dos en su equipo, directa o
indirectamente. Una persona cuenta como parte de su propio equipo.

Organigrama de los ejemplos:
  A -> B, C     B -> D, E     C -> F, G     D -> H, I

Ejemplo 1:  reportOne = E, reportTwo = I  ->  B
  I está bajo D, y D y E reportan a B.
Ejemplo 2:  reportOne = H, reportTwo = G  ->  A
  Solo se juntan en la raíz.
Ejemplo 3:  reportOne = D, reportTwo = H  ->  D
  H reporta a D, y D está en su propio equipo.

Restricciones:
  2 <= número de personas <= 10^5
  reportOne y reportTwo son personas distintas de la empresa.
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
mvn -q -pl 10-recursion/08-lowest-common-manager test
```

---

© PotentialX — https://potentialx.tech
