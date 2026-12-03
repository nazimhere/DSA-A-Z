import java.util.*;

class Solution {
    public int[][] merge(int[][] intervals) {
        // Start time se sort karo
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);

        List<int[]> ans = new ArrayList<>();

        for (int[] x : intervals) {
            // Agar answer khali hai
            if (ans.isEmpty()) {
                ans.add(x);
            } else {
                // Answer ka last interval lo
                int[] last = ans.get(ans.size() - 1);

                // Overlap check
                if (x[0] <= last[1]) {
                    // Merge karo
                    last[1] = Math.max(last[1], x[1]);
                } else {
                    // Overlap nahi hai, naya add karo
                    ans.add(x);
                }
            }
        }

        return ans.toArray(new int[0][]);
    }
}