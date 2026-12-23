
class Solution {
    public double findMaxAverage(int[] nums, int k) {

        int sum = 0;
        int maxSum = Integer.MIN_VALUE;

        int left = 0;
        int right = 0;

        while(right < nums.length)
        {
            sum = sum + nums[right];

            // When window size becomes k
            if(right - left + 1 == k)
            {
                maxSum = Math.max(maxSum, sum);

                sum = sum - nums[left];
                left++;
            }

            right++;
        }

        return (double) maxSum / k;
    }
}




/*class Solution {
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
}*/