# Group Anagrams

Strings 08 - Group Anagrams · Nivel: Medio

```text
Dado un arreglo de cadenas strs, agrúpalas por anagramas: palabras
con las mismas letras en otro orden. Puedes dar los grupos en
cualquier orden.

Ejemplo 1:  strs = ["eat","tea","tan","ate","nat","bat"]
            ->  [["bat"],["nat","tan"],["ate","eat","tea"]]
Ejemplo 2:  strs = [""]   ->  [[""]]
Ejemplo 3:  strs = ["a"]  ->  [["a"]]

Restricciones:
  1 <= strs.length <= 10^4
  0 <= strs[i].length <= 100,  solo letras minúsculas.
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
mvn -q -pl 04-strings/08-group-anagrams test
```

---

© PotentialX — https://potentialx.tech
