class Solution {
    public int singleNonDuplicate(int[] nums) {
        Map<Integer, Integer> count = new HashMap<>();

        // Count occurrences
        for (int i = 0; i < nums.length; i++) {
            count.put(nums[i], count.getOrDefault(nums[i], 0) + 1);
        }

        // Find the number that occurs once
        for (int i = 0; i < nums.length; i++) {
            if (count.get(nums[i]) == 1) {
                return nums[i];
            }
        }

        return -1;
    }
}