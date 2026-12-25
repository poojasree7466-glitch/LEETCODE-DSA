class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int l=0,r=0,p=1,n=nums.length,count=0;
        if (k <= 1) {
            return 0;
        }
        while(r<n)
        {
            p=p*nums[r];
            while(p>=k)
            {
                p=p/nums[l];
                l++;
            }
            count+=r-l+1;
            r++;
        }
        return count;
    }
}