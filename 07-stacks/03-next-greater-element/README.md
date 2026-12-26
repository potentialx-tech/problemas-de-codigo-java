# Next Greater Element

Stacks 03 - Next Greater Element · Nivel: Medio

```text
Recibes un arreglo circular nums: después del último elemento sigue el
primero. Para cada posición, regresa el primer número mayor que
aparece al avanzar hacia adelante, dando la vuelta si hace falta. Si
no existe, pon -1.

Ejemplo 1:
  Entrada: nums = [1,2,1]
  Salida:  [2,-1,2]
  Explicación: el último 1 da la vuelta y encuentra el 2.

Ejemplo 2:
  Entrada: nums = [1,2,3,4,3]
  Salida:  [2,3,4,-1,4]
  Explicación: nadie es mayor que el 4; el último 3 lo encuentra
  al dar la vuelta.

Restricciones:
  1 <= nums.length <= 10^4
  -10^9 <= nums[i] <= 10^9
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
mvn -q -pl 07-stacks/03-next-greater-element test
```

---

© PotentialX — https://potentialx.tech
