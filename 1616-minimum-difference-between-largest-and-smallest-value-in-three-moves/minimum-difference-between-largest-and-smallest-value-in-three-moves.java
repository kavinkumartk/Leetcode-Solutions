class Solution {
    public int minDifference(int[] nums) {
        int min=Integer.MAX_VALUE;
        int n=nums.length;
        if(n<=4) return 0;
        Arrays.sort(nums);
        for(int i=0;i<4;i++)
        {
            int diff=nums[n-4+i]-nums[i];
            min=Math.min(min,diff);
        }
        return min;
    }
}