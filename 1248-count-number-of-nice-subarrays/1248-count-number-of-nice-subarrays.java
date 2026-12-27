class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
     
         return atMost(nums, k) - atMost(nums, k - 1);
    }
     public int atMost(int[] nums, int k) {

        int left=0;
        int right=0;
        int sum=0;
        int count=0;
        if(k < 0)
        {
            return 0;
        }
        while(right<nums.length)
        {
            sum = sum + (nums[right]%2);
            while(sum > k)
            {
                sum = sum - (nums[left]%2);
                left++;
            }
            count = count + (right-left +1);
            right++;
        }
        return count;
    }
}   
