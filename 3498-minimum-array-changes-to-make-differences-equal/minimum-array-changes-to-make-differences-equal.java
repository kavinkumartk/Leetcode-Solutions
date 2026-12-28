class Solution {
    public int minChanges(int[] nums, int k) {
        int n = nums.length;
        int[] diff = new int[k + 2];

        for (int i = 0; i < n / 2; i++) {
            int a = nums[i];
            int b = nums[n - 1 - i];

            int maxDiff = Math.max(
                Math.max(a, b), k - Math.min(a, b)
            );

            int currentDiff = Math.abs(a - b);

            diff[0]++;
            diff[maxDiff + 1]++;

            diff[currentDiff]--;
            diff[currentDiff + 1]++;
        }

        int ans = n;
        int changes = 0;

        for (int i = 0; i <= k; i++) {
            changes += diff[i];
            ans = Math.min(ans, changes);
        }

        return ans;
    }
}