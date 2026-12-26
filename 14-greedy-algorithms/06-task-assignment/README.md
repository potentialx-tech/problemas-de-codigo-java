# Task Assignment

Greedy Algorithms 06 - Task Assignment · Nivel: Medio

```text
Tienes k trabajadores y un arreglo tasks de 2k duraciones. Cada trabajador
recibe exactamente dos tareas y las hace una después de otra; todos
trabajan al mismo tiempo. El trabajo termina cuando acaba el trabajador
más tardado. Reparte las tareas para que el trabajo termine lo antes
posible y regresa las k parejas de índices. Si hay varias respuestas
óptimas, cualquiera vale.

Ejemplo 1:  k = 2, tasks = [3, 5, 2, 3] -> [[2, 1], [0, 3]]
  Duraciones 2 + 5 = 7 y 3 + 3 = 6: termina en 7.
Ejemplo 2:  k = 3, tasks = [3, 5, 4, 2, 4, 6] -> [[3, 5], [0, 1], [2, 4]]
  2 + 6, 3 + 5 y 4 + 4: las tres parejas tardan 8.
Ejemplo 3:  k = 1, tasks = [4, 7] -> [[0, 1]]
  Un solo trabajador hace las dos: 11.

Restricciones:
  1 <= k <= 10^5
  tasks.length == 2k
  1 <= tasks[i] <= 10^5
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
mvn -q -pl 14-greedy-algorithms/06-task-assignment test
```

---

© PotentialX — https://potentialx.tech
