# LRU Cache

Linked Lists 09 - LRU Cache · Nivel: Muy difícil

```text
Diseña una caché con capacidad fija y las operaciones get(key) y
put(key, value). Si está llena, put expulsa la llave menos usada
recientemente. get regresa -1 si no existe. Ambas en O(1).

Ejemplo:  LRUCache(2)
  put(1,1)  put(2,2)  get(1) -> 1  put(3,3)  get(2) -> -1
  put(4,4)  get(1) -> -1  get(3) -> 3  get(4) -> 4

Restricciones:
  1 <= capacity <= 3000
  0 <= key <= 10^4,  0 <= value <= 10^5
  Hasta 2 * 10^5 llamadas a get y put.
```

## Archivos

- [`LRUCache.java`](LRUCache.java)
- [`LRUCacheTest.java`](LRUCacheTest.java)
- [`Main.java`](Main.java)

## Cómo correrlo

```bash
# el main del video
javac -d out LRUCache.java Main.java
java -cp out Main

# las pruebas (desde la raíz del repo)
mvn -q -pl 08-linked-lists/09-lru-cache test
```

---

© PotentialX — https://potentialx.tech
