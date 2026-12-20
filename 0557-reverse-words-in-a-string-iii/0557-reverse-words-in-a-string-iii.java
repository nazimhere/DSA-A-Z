class Solution {
    public String reverseWords(String s) {
        char[] c = s.toCharArray();
        int n = c.length;
        int start = 0;
        for (int i = 0; i <= n; i++) {
            if (i == n || c[i] == ' ') {
                int l = start, r = i - 1;
                while (l < r) {
                    char t = c[l];
                    c[l++] = c[r];
                    c[r--] = t;
                }
                start = i + 1;
            }
        }
        return new String(c);
    }
}