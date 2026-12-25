class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n=nums.length,l=0,r=0,sum=0,len=0,min=Integer.MAX_VALUE;
        while(r<n)
        {
            sum+=nums[r];
            while(sum>=target)
            {
                sum-=nums[l];
                len=r-l+1;
                min=Math.min(min,len);
                l++;
            }
           r++;
        }
        if(min==Integer.MAX_VALUE)
            {
                return 0;
            }
        return min;
    }
}