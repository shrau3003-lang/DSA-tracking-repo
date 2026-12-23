class Solution {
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
}