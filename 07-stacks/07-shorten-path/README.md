# Shorten Path

Stacks 07 - Shorten Path · Nivel: Difícil

```text
Recibes path, una ruta absoluta estilo Unix. Regresa su forma más
corta. Un "." es la carpeta actual, ".." sube a la carpeta de arriba y
varias "/" seguidas valen como una. Cualquier otro nombre, como "...",
es una carpeta normal. La respuesta empieza con "/", separa las
carpetas con una sola "/" y no termina en "/" (salvo la raíz).

Ejemplo 1:
  Entrada: path = "/home//foo/"
  Salida:  "/home/foo"
  Explicación: la diagonal doble y la del final sobran.

Ejemplo 2:
  Entrada: path = "/home/user/Documents/../Pictures"
  Salida:  "/home/user/Pictures"
  Explicación: el ".." cancela a Documents.

Ejemplo 3:
  Entrada: path = "/../"
  Salida:  "/"
  Explicación: desde la raíz no hay a dónde subir.

Restricciones:
  1 <= path.length <= 3000
  path tiene letras, dígitos, ".", "/" y "_".
  path es una ruta absoluta válida.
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
mvn -q -pl 07-stacks/07-shorten-path test
```

---

© PotentialX — https://potentialx.tech
