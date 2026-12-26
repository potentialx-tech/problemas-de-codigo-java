import java.util.ArrayList;
import java.util.List;

public class Solution {
    private static final String[] KEYS = {
        "0", "1", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"
    };

    public List<String> phoneNumberMnemonics(String phone) {
        List<String> result = new ArrayList<>();
        backtrack(phone, 0, new char[phone.length()], result);
        return result;
    }

    private void backtrack(String phone, int idx,
                           char[] current, List<String> result) {
        if (idx == phone.length()) {   // caso base
            result.add(new String(current));
            return;
        }
        for (char c : KEYS[phone.charAt(idx) - '0'].toCharArray()) {
            current[idx] = c;                    // elegir
            backtrack(phone, idx + 1, current, result);   // bajar
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.phoneNumberMnemonics("2"));
        System.out.println(s.phoneNumberMnemonics("23"));
        List<String> r = s.phoneNumberMnemonics("1905");
        System.out.println(r.size() + " " + r);
    }
}
