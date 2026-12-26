# Max Subset Sum No Adjacent

Dynamic Programming 01 - Max Subset Sum No Adjacent · Nivel: Medio

```text
Hay una fila de casas y nums[i] es el dinero que guarda la casa i.
Si se toman dos casas vecinas la misma noche, suena la alarma. Regresa
la mayor cantidad de dinero que se puede juntar sin tomar nunca dos
casas que estén una junto a la otra.

Ejemplo 1:  nums = [1,2,3,1]  ->  4
  Explicación: casa 0 (1) + casa 2 (3) = 4.

Ejemplo 2:  nums = [2,7,9,3,1]  ->  12
  Explicación: casa 0 (2) + casa 2 (9) + casa 4 (1) = 12.

Restricciones:
  1 <= nums.length <= 100
  0 <= nums[i] <= 400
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
mvn -q -pl 15-dynamic-programming/01-max-subset-sum-no-adjacent test
```

---

© PotentialX — https://potentialx.tech
