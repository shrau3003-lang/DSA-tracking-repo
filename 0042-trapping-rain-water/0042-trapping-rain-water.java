class Solution {
    public int trap(int[] height) {
    int leftmax =0;
    int rightmax = 0;
    int total = 0;
    int left = 0;
    int right = height.length - 1;

    while(left < right)
    {
        if(height[left] <= height[right])
        {
            if(leftmax > height[left])
            {
                total = total + leftmax - height[left];
            }
            else
            {
                leftmax = height[left];
            }
             left++;
        }
        else
        {
            if(rightmax > height[right] )
            {
                total += rightmax - height[right];
            }
            else
            {
                rightmax = height[right];
            }
            right = right - 1;
        }
    }
    return total;
    }
}








/*class Solution {
    public int trap(int[] height) {

        int n = height.length;
        int total = 0;
        int leftMax = Integer.MIN_VALUE;
        
        int suffixMax[] = new int[n];

       
        suffixMax[n-1] = height[n-1];
        for(int i=n-2; i>=0; i--)
        {
            suffixMax[i] = Math.max(suffixMax[i+1] , height[i]);
        }

        for(int i=0; i<n; i++)
        {
            leftMax = Math.max(leftMax, height[i]);
            int rightMax = suffixMax[i];

            if(height[i]<leftMax && height[i]<rightMax)
            {
              total += Math.min(leftMax, rightMax) - height[i];
            }
        }
        return total;
    }
}*/





/*class Solution {
    public int trap(int[] height) {

        int n = height.length;
        int total = 0;
        int prefixMax[] = new int[n];
        int suffixMax[] = new int[n];

        prefixMax[0] = height[0];
        for(int i=1; i<n; i++)
        {
            prefixMax[i] = Math.max(prefixMax[i-1], height[i]);
        }

        suffixMax[n-1] = height[n-1];
        for(int i=n-2; i>=0; i--)
        {
            suffixMax[i] = Math.max(suffixMax[i+1] , height[i]);
        }

        for(int i=0; i<n; i++)
        {
            int leftMax = prefixMax[i];
            int rightMax = suffixMax[i];

            if(height[i]<leftMax && height[i]<rightMax)
            {
              total += Math.min(leftMax, rightMax) - height[i];
            }
        }
        return total;
    }
}*/