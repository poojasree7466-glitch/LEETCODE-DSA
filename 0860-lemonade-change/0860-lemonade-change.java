class Solution {
    public boolean lemonadeChange(int[] bills) {
        int fives=0;
        int tens=0;
        int twenty=0;
        for(int i:bills)
        {
            if(i==5)
            {
                fives++;
            }
            else if(i==10)
            {
                tens++;
                if(fives>0)
                {
                     fives--;
                }
                else
                {
                    return false;
                }
            }
            else if(i==20)
            {
                twenty++;
                if(tens>=1&&fives>=1)
                {
                    tens--;
                    fives--;
                }
                else if(fives>=3)
                {
                    fives-=3;
                }
                else
                {
                    return false;
                }
            }
            else
           {
            return false;
           }
            
        }
        return true;
    }
}