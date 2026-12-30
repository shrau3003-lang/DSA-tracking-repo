class Solution {
    public int[] nextGreaterElements(int[] nums) {

        Stack<Integer> st = new Stack<>();

        int ans[] = new int[nums.length];

        for(int i=2*nums.length-1; i>=0; i--)
        {
            int index = i % nums.length;

            while(!st.isEmpty() && st.peek() <= nums[index])
            {
                st.pop();
            }

            if(i < nums.length)
            {
                if(st.isEmpty())
                {
                    ans[index] = -1;
                }
                else
                {
                    ans[index] = st.peek();
                }
            }

            st.push(nums[index]);
        }

        return ans;
    }
}




/*class Solution {
    public int[] nextGreaterElements(int[] nums) {
    int ans[] = new int[nums.length];
    for(int i=0; i<nums.length; i++)
    {
        ans[i] = -1;
    }
      for(int i=0; i<nums.length; i++)
      {
        for(int j=1; j<nums.length; j++)
        {
             int index = (i+j) % nums.length;
             if(nums[index]>nums[i])
             { 
                ans[i]=nums[index];
                break;
             }
         }
      }   
      return ans; 
    }
}*/