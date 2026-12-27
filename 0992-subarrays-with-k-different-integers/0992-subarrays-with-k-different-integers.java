class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {

         return atMost(nums, k) - atMost(nums, k - 1);
    }
      public int atMost(int[] nums, int k) 
      {
        HashMap<Integer, Integer> map = new HashMap<>();
        int left=0;
        int right=0;
        int count=0;
        while(right<nums.length)
        {
            if(!map.containsKey(nums[right]))
            {
                map.put(nums[right], 1);
            }
            else
            {
                map.put(nums[right], map.get(nums[right])+1);
            }
            while(map.size() > k)
            {
                map.put(nums[left], map.get(nums[left])-1);
                if(map.get(nums[left])==0)
                {
                    map.remove(nums[left]);
                }
                left++;
            }
            count = count + (right -left + 1); 
            right++;
        }
        return count;
    }
}

/*class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {
 
 int count =0;
 for(int i=0; i<nums.length; i++)
 {
    HashMap<Integer, Integer> map = new HashMap<>();
    for(int j=i; j<nums.length; j++)
    {
        if(!map.containsKey(nums[j]))
        {
            map.put(nums[j], 1);
        }
        else
        {
            map.put(nums[j], map.get(nums[j])+1);
        }
         if(map.size() == k)
        {
              count++;
        } 
        else
        if(map.size()>k)
        {
            break;
        }
    }
 }
 return count;
    }
}*/