import java.util.ArrayDeque;
import java.util.Deque;

public class Solution {
    public static String simplifyPath(String path) {
        Deque<String> pila = new ArrayDeque<>();
        for (String parte : path.split("/")) {
            if (parte.isEmpty() || parte.equals(".")) {
                continue;               // // o . no cambian nada
            } else if (parte.equals("..")) {
                if (!pila.isEmpty()) pila.pop();  // sube un nivel
            } else {
                pila.push(parte);
            }
        }
        StringBuilder sb = new StringBuilder();
        // la pila está al revés: el fondo es la primera carpeta
        while (!pila.isEmpty()) {
            sb.append("/").append(pila.pollLast());
        }
        return sb.length() == 0 ? "/" : sb.toString();
    }

    public static void main(String[] args) {
        for (String r : new String[]{"/home//foo/",
                "/home/user/Documents/../Pictures", "/../"})
            System.out.println(simplifyPath(r));
    }
}
