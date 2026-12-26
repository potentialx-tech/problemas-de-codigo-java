# Sunset Views

Stacks 04 - Sunset Views · Nivel: Medio

```text
Recibes heights, las alturas de n edificios en fila. El mar está a la
derecha del último. Un edificio ve el mar si todos los que tiene a su
derecha son más bajos que él. Regresa los índices de los edificios
que ven el mar, de menor a mayor.

Ejemplo 1:
  Entrada: heights = [4,2,3,1]
  Salida:  [0,2,3]
  Explicación: el edificio 1 no ve el mar porque el 2 es más alto.

Ejemplo 2:
  Entrada: heights = [4,3,2,1]
  Salida:  [0,1,2,3]
  Explicación: van bajando, así que todos lo ven.

Ejemplo 3:
  Entrada: heights = [1,3,2,4]
  Salida:  [3]
  Explicación: el último es el más alto y tapa a todos.

Restricciones:
  1 <= heights.length <= 10^5
  1 <= heights[i] <= 10^9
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
mvn -q -pl 07-stacks/04-sunset-views test
```

---

© PotentialX — https://potentialx.tech
