# Index Equals Value

Searching 07 - Index Equals Value · Nivel: Difícil

```text
Recibes un arreglo arr de enteros distintos, ordenado de menor a
mayor. Regresa el índice i más chico tal que arr[i] == i. Si no
existe ninguno, regresa -1.

Ejemplo 1:
  Entrada: arr = [-10,-5,0,3,7]
  Salida: 3
  Explicación: arr[3] vale 3.

Ejemplo 2:
  Entrada: arr = [0,2,5,8,17]
  Salida: 0
  Explicación: arr[0] vale 0.

Ejemplo 3:
  Entrada: arr = [-10,-5,3,4,7,9]
  Salida: -1
  Explicación: ningún valor coincide con su índice.

Restricciones:
  1 <= arr.length < 10^4
  -10^9 <= arr[i] <= 10^9
  Los valores son distintos y están en orden ascendente.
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
mvn -q -pl 05-searching/07-index-equals-value test
```

---

© PotentialX — https://potentialx.tech
