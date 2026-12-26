# Three Number Sum

Arrays 05 - Three Number Sum · Nivel: Medio

```text
Dado un arreglo de enteros, regresa todas las ternas de elementos en
posiciones distintas que sumen cero. La respuesta no puede traer la
misma terna repetida.

Ejemplo 1:  nums = [-1,0,1,2,-1,-4]  ->  [[-1,-1,2],[-1,0,1]]
Ejemplo 2:  nums = [0,1,1]           ->  []
Ejemplo 3:  nums = [0,0,0]           ->  [[0,0,0]]

Restricciones:
  3 <= nums.length <= 3000
  -10^5 <= nums[i] <= 10^5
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
mvn -q -pl 03-arrays/05-three-number-sum test
```

---

© PotentialX — https://potentialx.tech
