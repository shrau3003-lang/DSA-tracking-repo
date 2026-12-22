class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int left = 0;
        int right = k-1;
        int sum = 0;
        int max = Integer.MIN_VALUE;
        for(int i=left; i<k; i++)
        {
              sum = sum + nums[i];
        }
        max = sum;

        while(right<nums.length-1)
        {
            sum = sum - nums[left];
            left++;
            right++;
            sum = sum + nums[right];
            max = Math.max(max, sum);
        }
        double avg = (double) max / k;
        return avg;
    }
}