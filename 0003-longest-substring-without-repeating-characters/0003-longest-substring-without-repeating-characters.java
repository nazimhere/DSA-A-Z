class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int left = 0;
        int maxLength = 0;

        HashSet<Character> window = new HashSet<>();

        for (int right = 0; right < n; right++) {
            char current = s.charAt(right);

            // If current character is already in the window,
            // remove characters from the left until it is removed
            while (window.contains(current)) {
                window.remove(s.charAt(left));
                left++;
            }

            // Add the current character to the window
            window.add(current);

            // Update answer
            int length = right - left + 1;
            if (length > maxLength) {
                maxLength = length;
            }
        }

        return maxLength;
    }
}