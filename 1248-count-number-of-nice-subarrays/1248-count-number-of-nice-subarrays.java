class Solution {
    public static int atmost(int nums[],int k)
    {
int n=nums.length,l=0,r=0,count=0,c=0;
        while(r<n)
        {
            if(nums[r]%2!=0)
            {
                count++;
            }
            while(count>k)
            {
                if(nums[l]%2!=0)
                {
                count--;
                }
                l++;
            }
            c+=r-l+1;
            r++;
        }
        return c;
    }
    public int numberOfSubarrays(int[] nums, int k) {
        int q=atmost(nums,k)-atmost(nums,k-1);
        return q;
    }
}