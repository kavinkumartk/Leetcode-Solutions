class Solution {
    public int maxDistinctElements(int[] nums, int k) {
        Arrays.sort(nums);
        int prev = Integer.MIN_VALUE;
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            int curr = Math.max(nums[i] - k, prev + 1);
            if (curr <= nums[i] + k) {
                count++;
                prev = curr;
            }
        }
        return count;
    }
}