# Cycle In Graph

Graphs 03 - Cycle In Graph · Nivel: Medio

```text
Hay numCourses cursos, numerados de 0 a numCourses - 1. Cada pareja
[a, b] de prerequisites dice que para tomar el curso a debes haber
aprobado antes el curso b. Regresa true si es posible terminar todos
los cursos, y false si no.

Ejemplo 1:  numCourses = 2, prerequisites = [[1,0]]       ->  true
Ejemplo 2:  numCourses = 2, prerequisites = [[1,0],[0,1]] ->  false

Restricciones:
  1 <= numCourses <= 2000
  0 <= prerequisites.length <= 5000
  0 <= a, b < numCourses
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
mvn -q -pl 13-graphs/03-cycle-in-graph test
```

---

© PotentialX — https://potentialx.tech
