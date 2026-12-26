# Largest Rectangle Under Skyline

Stacks 06 - Largest Rectangle Under Skyline · Nivel: Difícil

```text
Recibes heights, las alturas de unas barras de ancho 1 puestas una
junto a otra. Regresa el área del rectángulo más grande que cabe
completo dentro de las barras.

Ejemplo 1:
  Entrada: heights = [2,1,5,6,2,3]
  Salida:  10
  Explicación: las barras de 5 y 6 forman un rectángulo de alto 5
  y ancho 2.

Ejemplo 2:
  Entrada: heights = [2,4]
  Salida:  4
  Explicación: la barra de 4 sola, o las dos barras con alto 2.

Restricciones:
  1 <= heights.length <= 10^5
  0 <= heights[i] <= 10^4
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
mvn -q -pl 07-stacks/06-largest-rectangle-under-skyline test
```

---

© PotentialX — https://potentialx.tech
