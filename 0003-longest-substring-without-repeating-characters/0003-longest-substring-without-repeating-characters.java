class Solution {
    public int lengthOfLongestSubstring(String s) {

   HashMap<Character, Integer> map = new HashMap<>();

   int left =0;
   int right = 0;
   int maxlength = 0;
   while(right < s.length())
   {
    if(!map.containsKey(s.charAt(right)))
    {
        map.put(s.charAt(right), right);
        maxlength = Math.max(maxlength, right-left+1);
        right++;
        
    }
    else
    {
        left = Math.max(left,map.get(s.charAt(right)) + 1);
        map.put(s.charAt(right), right);
        maxlength = Math.max(maxlength, right-left+1);
        right++;
    }
   
   }
   return maxlength;
    }
}




/*class Solution {
    public int lengthOfLongestSubstring(String s) {

        int maxlength = 0;

        for(int i=0; i<s.length(); i++)
        {
           int hashtable[] = new int[255]; 
            for(int j=i; j<s.length(); j++)
            {
                   if(hashtable[s.charAt(j)]==1)
                   {
                    break;
                   }
               
                maxlength = Math.max(maxlength, j-i+1);
                hashtable[s.charAt(j)]=1;
            }
        }
        return maxlength;
    }
}*/