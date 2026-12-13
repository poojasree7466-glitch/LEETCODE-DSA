import java.io.*;
import java.util.*;
class Solution {
    public int subarraySum(int[] nums, int k) {
        int n=nums.length;
        long sum=0;
        int count=0;
        HashMap<Long,Integer>hm=new HashMap<>();
        hm.put(0L,1);
        for(int i=0;i<n;i++)
        {
          sum=sum+nums[i];
          if(hm.containsKey(sum-k))
          {
            count=count+hm.get(sum-k);
          }
          hm.put(sum,hm.getOrDefault(sum,0)+1);
        }
        return count;
    }
}