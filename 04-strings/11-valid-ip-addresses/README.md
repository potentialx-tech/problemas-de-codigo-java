# Valid IP Addresses

Strings 11 - Valid IP Addresses · Nivel: Medio

```text
Una IP válida son cuatro números entre 0 y 255 separados por
puntos, sin ceros a la izquierda: "0" sí vale, "01" no. Recibes
un texto s de solo dígitos. Regresa todas las IP válidas que salen
de poner tres puntos en s, sin cambiar ni mover dígitos.

Ejemplo 1:  s = "25525511135"
            ->  ["255.255.11.135", "255.255.111.35"]
Ejemplo 2:  s = "0000"  ->  ["0.0.0.0"]
Ejemplo 3:  s = "101023"
            ->  ["1.0.10.23", "1.0.102.3", "10.1.0.23",
                 "10.10.2.3", "101.0.2.3"]

Restricciones:
  1 <= s.length <= 20
  s tiene solo dígitos.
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
mvn -q -pl 04-strings/11-valid-ip-addresses test
```

---

© PotentialX — https://potentialx.tech
