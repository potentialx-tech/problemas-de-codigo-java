# Valid Starting City

Greedy Algorithms 05 - Valid Starting City · Nivel: Medio

```text
Hay n ciudades en un circuito. distances[i] es la distancia de la ciudad i
a la ciudad i + 1, y de la última se regresa a la primera. En cada ciudad
puedes cargar fuel[i] galones, y tu auto rinde mpg millas por galón.
Empiezas con el tanque vacío, cargas en la ciudad inicial y debes dar la
vuelta completa sin quedarte sin gasolina antes de llegar a ninguna
ciudad. El combustible total alcanza justo para la vuelta, y hay
exactamente una ciudad inicial válida. Regresa su índice.

Ejemplo 1:  distances = [30, 20, 10], fuel = [1, 3, 2], mpg = 10  ->  1
  Desde la 1: 30 - 20 = 10, 10 + 20 - 10 = 20, 20 + 10 - 30 = 0.
Ejemplo 2:  distances = [10, 40, 10], fuel = [5, 0, 1], mpg = 10  ->  0
  Desde la 0: 50 - 10 = 40, 40 + 0 - 40 = 0, 0 + 10 - 10 = 0.
Ejemplo 3:  distances = [20, 30, 10], fuel = [1, 0, 5], mpg = 10  ->  2

Restricciones:
  1 <= n <= 10^5
  1 <= distances[i] <= 10^4
  0 <= fuel[i] <= 10^4
  1 <= mpg <= 100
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
mvn -q -pl 14-greedy-algorithms/05-valid-starting-city test
```

---

© PotentialX — https://potentialx.tech
