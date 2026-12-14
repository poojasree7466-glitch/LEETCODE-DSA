class Solution {
    public int longestOnes(int[] nums, int k) {
        int l=0,r=0,max=0;
        int n=nums.length,zcount=0;
        while(r<n)
        {
            
            if(nums[r]==0)
            {
zcount++;
            }
            while(zcount>k)
            {
                if(nums[l]==0)
                {
                    zcount--;
                }
                l++;
            }
            max=Math.max(max,r-l+1);
            r++;
        }
        return max;
    }
}