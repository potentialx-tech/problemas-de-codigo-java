# Sum Of Linked Lists

Linked Lists 03 - Sum Of Linked Lists · Nivel: Medio

```text
Recibes dos listas ligadas no vacías, `l1` y `l2`, que representan dos
enteros no negativos. Cada nodo guarda un solo dígito y los dígitos van
en orden inverso: la cabeza es la unidad. Regresa la suma de los dos
números como una lista con el mismo formato.

Ejemplo 1:  l1 = [2,4,3], l2 = [5,6,4]  ->  [7,0,8]
  342 + 465 = 807.
Ejemplo 2:  l1 = [0], l2 = [0]  ->  [0]
Ejemplo 3:  l1 = [9,9,9,9,9,9,9], l2 = [9,9,9,9]  ->  [8,9,9,9,0,0,0,1]
  9999999 + 9999 = 10009998.

Restricciones:
  El número de nodos de cada lista está en el rango [1, 100].
  0 <= Node.val <= 9
  Ninguna lista tiene ceros a la izquierda, salvo el número 0.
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
mvn -q -pl 08-linked-lists/03-sum-of-linked-lists test
```

---

© PotentialX — https://potentialx.tech
