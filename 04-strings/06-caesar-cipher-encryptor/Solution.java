public class Solution {
    public String shiftingLetters(String s, int[] shifts) {
        char[] letters = s.toCharArray();
        int total = 0;
        for (int i = letters.length - 1; i >= 0; i--) {
            total = (total + shifts[i]) % 26;
            letters[i] = (char) ('a' + (letters[i] - 'a' + total) % 26);
        }
        return new String(letters);
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.shiftingLetters("abc", new int[] {3, 5, 9}));
        System.out.println(s.shiftingLetters("aaa", new int[] {1, 2, 3}));
    }
}
