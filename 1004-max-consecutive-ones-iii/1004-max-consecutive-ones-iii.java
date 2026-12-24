class Solution {
    public int longestOnes(int[] nums, int k) {
    
    int left = 0;
    int right = 0;
    int maxlength = 0;
    int n = nums.length;
    int countzero=0;
    while(right<n)
    {
         if(nums[right]==0)
         {
            countzero++;
         }
         if(countzero <= k)
         {
            maxlength = Math.max(maxlength, right-left+1);   
         }
        right++;
        while(countzero > k)
        {
           if(nums[left]==0)
           {
            countzero--;
           }
            left++;
        }
    }
    return maxlength;
    }
}







/*
class Solution {
    public int longestOnes(int[] nums, int k) {
        int maxlength = 0;
        int n = nums.length;
        for(int i=0; i<n; i++)
        {
            int countzero = 0;
            for(int j=i; j<n; j++)
            {
                if(nums[j]==0)
                {
                    countzero++;
                }
                if(countzero <= k)
                {
                    maxlength = Math.max(maxlength, j-i+1);
                }
                if(countzero > k)
                {
                    break;
                }
            }
        }
        return maxlength;
    }
}*/