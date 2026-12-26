public class Solution {
    public static boolean isPalindrome(String s) {
        // i desde el inicio, j desde el final
        int i = 0, j = s.length() - 1;
        while (i < j) {
            // brincamos lo que no es letra ni dígito
            while (i < j && !Character.isLetterOrDigit(s.charAt(i))) {
                i++;
            }
            while (i < j && !Character.isLetterOrDigit(s.charAt(j))) {
                j--;
            }
            char a = Character.toLowerCase(s.charAt(i));
            char b = Character.toLowerCase(s.charAt(j));
            if (a != b) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isPalindrome("Roma, amor"));
        System.out.println(isPalindrome("Roma, amar"));
    }
}
