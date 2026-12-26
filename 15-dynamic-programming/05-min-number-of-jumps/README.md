# Min Number Of Jumps

Dynamic Programming 05 - Min Number Of Jumps · Nivel: Difícil

```text
Recibes un arreglo nums y empiezas en la posición 0. El valor nums[i]
es el salto más largo que puedes dar desde la posición i: puedes caer
en cualquier posición de i + 1 a i + nums[i]. Regresa el menor número
de saltos para llegar a la última posición. Siempre se puede llegar.

Ejemplo 1:  nums = [2,3,1,1,4]  ->  2
  Explicación: salta 1 lugar hasta el 3, y luego 3 lugares al final.

Ejemplo 2:  nums = [2,3,0,1,4]  ->  2

Restricciones:
  1 <= nums.length <= 10^4
  0 <= nums[i] <= 1000
  Se garantiza que se puede llegar a nums[n - 1].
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
mvn -q -pl 15-dynamic-programming/05-min-number-of-jumps test
```

---

© PotentialX — https://potentialx.tech
