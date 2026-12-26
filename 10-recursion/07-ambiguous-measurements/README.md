# Ambiguous Measurements

Recursion 07 - Ambiguous Measurements · Nivel: Difícil

```text
Tienes tazas medidoras imprecisas: la taza [a, b] siempre vierte entre a
y b mililitros, pero no sabes cuánto exactamente. Puedes usar cada taza
las veces que quieras y no puedes tirar líquido. Dados los rangos de las
tazas y un rango objetivo [low, high], di si puedes garantizar que el
total vertido quede dentro de [low, high], sin importar cuánto vierta
cada taza.

Ejemplo 1:  cups = [[50, 60], [100, 120]], low = 130, high = 180  ->  true
  Una de cada una da entre 150 y 180.
Ejemplo 2:  cups = [[50, 65]], low = 100, high = 120  ->  false
  Una taza no llega a 100 y dos pueden dar hasta 130.
Ejemplo 3:  cups = [[15, 22]], low = 30, high = 45  ->  true
  Dos tazas dan entre 30 y 44.

Restricciones:
  1 <= cups.length <= 20
  1 <= a <= b <= 1000
  0 <= low <= high <= 1000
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
mvn -q -pl 10-recursion/07-ambiguous-measurements test
```

---

© PotentialX — https://potentialx.tech
