class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int maxLength = 0;

        for (int i = 0; i < n; i++) {

            // This array remembers whether a character is already used
            boolean[] seen = new boolean[128];

            for (int j = i; j < n; j++) {
                char current = s.charAt(j);

                // If current character already appeared, stop this substring
                if (seen[current] == true) {
                    break;
                }

                // Mark it as seen
                seen[current] = true;

                // Current substring is from i to j
                int length = j - i + 1;

                if (length > maxLength) {
                    maxLength = length;
                }
            }
        }

        return maxLength;
    }
}