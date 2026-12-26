# Water Area

Dynamic Programming 04 - Water Area · Nivel: Difícil

```text
Recibes n enteros no negativos que representan las alturas de unas
columnas de ancho 1 puestas una junto a otra. Después de llover, el
agua se queda atrapada entre las columnas. Regresa cuántas unidades
de agua quedan atrapadas en total.

Ejemplo 1:  height = [0,1,0,2,1,0,1,3,2,1,2,1]  ->  6
  Explicación: se juntan 6 unidades en los huecos entre columnas.

Ejemplo 2:  height = [4,2,0,3,2,5]  ->  9
  Explicación: 0 + 2 + 4 + 1 + 2 + 0 = 9.

Restricciones:
  n == height.length
  1 <= n <= 2 * 10^4
  0 <= height[i] <= 10^5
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
mvn -q -pl 15-dynamic-programming/04-water-area test
```

---

© PotentialX — https://potentialx.tech
