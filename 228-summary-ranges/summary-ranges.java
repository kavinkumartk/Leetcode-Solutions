class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String> res=new ArrayList<>();
        int i=0;
        while(i<nums.length)
        {
            int st=nums[i];
            while(i+1<nums.length && nums[i+1]==nums[i]+1)
            {
                i++;
            }
            if(st==nums[i])
            {
                res.add(String.valueOf(nums[i]));
            }
            else
            {
                res.add(st+"->"+nums[i]);
            }
            i++;
        }
        return res;
    }
}