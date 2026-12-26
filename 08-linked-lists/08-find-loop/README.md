# Find Loop

Linked Lists 08 - Find Loop · Nivel: Difícil

```text
Recibes la cabeza head de una lista ligada. La lista puede tener un
ciclo: el último nodo, en vez de apuntar a null, apunta a un nodo
anterior. Regresa el nodo donde empieza el ciclo, o null si no hay
ciclo. pos solo indica, para los ejemplos, el índice del nodo al que
apunta el último; no es un parámetro. No modifiques la lista.

Ejemplo 1:  head = [3,2,0,-4], pos = 1  ->  nodo de índice 1
  El -4 regresa al 2, así que el ciclo empieza en el 2.
Ejemplo 2:  head = [1,2], pos = 0  ->  nodo de índice 0
Ejemplo 3:  head = [1], pos = -1  ->  null
  No hay ciclo.

Restricciones:
  El número de nodos está en el rango [0, 10^4].
  -10^5 <= Node.val <= 10^5
  pos es -1 o un índice válido de la lista.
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
mvn -q -pl 08-linked-lists/08-find-loop test
```

---

© PotentialX — https://potentialx.tech
