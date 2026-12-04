import java.util.*;

class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> l1 = new ArrayList<>();
        if (p.length() > s.length()) {
            return l1;
        }
        int[] a = new int[26];
        int[] b = new int[26];
        for (int i = 0; i < p.length(); i++) {
            a[p.charAt(i) - 'a']++;
        }
        for (int i = 0; i < p.length(); i++) {
            b[s.charAt(i) - 'a']++;
        }
        if (Arrays.equals(a, b)) {
            l1.add(0);
        }
        for (int i = 0; i < s.length() - p.length(); i++) {
            b[s.charAt(i) - 'a']--;
            b[s.charAt(i + p.length()) - 'a']++;
            if (Arrays.equals(a, b)) {
                l1.add(i + 1);
            }
        }
        return l1;
    }
}