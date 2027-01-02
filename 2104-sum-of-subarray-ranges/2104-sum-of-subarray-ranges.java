class Solution {
    public long subArrayRanges(int[] nums) {

        Stack<Integer> st = new Stack<>();

        long sumMax = 0;
        long sumMin = 0;

        int n = nums.length;

        // Sum of Subarray Minimums
        for(int i = 0; i <= n; i++)
        {
            while(!st.isEmpty() &&
                 (i == n || nums[st.peek()] >= nums[i]))
            {
                int index = st.pop();

                int left = st.isEmpty() ? -1 : st.peek();
                int right = i;

                long count = (long)(index - left) * (right - index);

                sumMin += count * nums[index];
            }

            st.push(i);
        }

        st.clear();

        // Sum of Subarray Maximums
        for(int i = 0; i <= n; i++)
        {
            while(!st.isEmpty() &&
                 (i == n || nums[st.peek()] <= nums[i]))
            {
                int index = st.pop();

                int left = st.isEmpty() ? -1 : st.peek();
                int right = i;

                long count = (long)(index - left) * (right - index);

                sumMax += count * nums[index];
            }

            st.push(i);
        }

        return sumMax - sumMin;
    }
}



/*class Solution {
    public long subArrayRanges(int[] nums) {
      int sum = 0;
      int largest = 0;
      int smallest = 0;
      for(int i=0; i<nums.length; i++)
      {
        largest = nums[i];
        smallest = nums[i];
        for(int j=i+1; j<nums.length; j++)
        {
            largest = Math.max(largest, nums[j]);
            smallest = Math.min(smallest, nums[j]);

            sum = sum + (largest - smallest);
        }
      } 
      return sum; 
    }
}*/