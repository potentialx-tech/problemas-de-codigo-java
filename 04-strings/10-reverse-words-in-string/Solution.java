public class Solution {
    public String reverseWords(String s) {
        StringBuilder result = new StringBuilder();
        int i = s.length() - 1;
        while (i >= 0) {
            while (i >= 0 && s.charAt(i) == ' ') {
                i--;
            }
            if (i < 0) {
                break;
            }
            int end = i;
            while (i >= 0 && s.charAt(i) != ' ') {
                i--;
            }
            if (result.length() > 0) {
                result.append(' ');
            }
            result.append(s, i + 1, end + 1);
        }
        return result.toString();
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        String q = "\"";
        System.out.println(q + s.reverseWords("the sky is blue") + q);
        System.out.println(q + s.reverseWords("  hello world  ") + q);
        System.out.println(q + s.reverseWords("a good   example") + q);
    }
}
