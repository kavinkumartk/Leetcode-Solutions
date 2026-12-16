class Solution {
    public long minSum(int[] nums1, int[] nums2) {
        long sum1 = 0;
        long sum2 = 0;
        int zero1 = 0;
        int zero2 = 0;
        for (int i = 0; i < nums1.length; i++) {
            sum1 += nums1[i];
            if (nums1[i] == 0) {
                zero1++;
            }
        }
        for (int i = 0; i < nums2.length; i++) {
            sum2 += nums2[i];
            if (nums2[i] == 0) {
                zero2++;
            }
        }
            long min1 = sum1 + zero1;
            long min2 = sum2 + zero2;
            if (min1 == min2) {
                return min1;
            }
            if (min1 < min2) {
                if (zero1 == 0) {
                    return -1;
                }
                return min2;
            }
            if (zero2 == 0)
            {
                return -1;
            }
            return min1;
    }
}