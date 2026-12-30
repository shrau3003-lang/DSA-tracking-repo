class Solution {
    public int nextGreaterElement(int n) {

        char arr[] = String.valueOf(n).toCharArray();

        int i = arr.length - 2;

        // Find first smaller element from right
        while(i >= 0 && arr[i] >= arr[i+1])
        {
            i--;
        }

        if(i < 0)
        {
            return -1;
        }

        // Find element greater than arr[i]
        int j = arr.length - 1;

        while(arr[j] <= arr[i])
        {
            j--;
        }

        // Swap
        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;

        // Reverse remaining elements
        int left = i+1;
        int right = arr.length-1;

        while(left < right)
        {
            char t = arr[left];
            arr[left] = arr[right];
            arr[right] = t;

            left++;
            right--;
        }

        long ans = Long.parseLong(new String(arr));

        if(ans > Integer.MAX_VALUE)
        {
            return -1;
        }

        return (int)ans;
    }
}