class Solution {
    public int characterReplacement(String s, int k) {
       
    HashMap<Character, Integer> map = new HashMap<>();
       int maxlength = 0;
       int left =0;
       int right =0 ;
       int maxfeq=0;
       while(right < s.length())
       {
           if(!map.containsKey(s.charAt(right)))
           {
            map.put(s.charAt(right), 1);
           }
           else
           {
            map.put(s.charAt(right), map.get(s.charAt(right))+1);
           }
         maxfeq = Math.max(maxfeq, map.get(s.charAt(right)));

        if((right-left+1) - maxfeq > k)
        {
           map.put(s.charAt(left), map.get(s.charAt(left))-1);
           if(map.get(s.charAt(left))==0)
           {
            map.remove(s.charAt(left));
           }
        left++;
        }
        if((right-left+1) - maxfeq <= k)
        {
          maxlength = Math.max(maxlength, right-left+1);
        }
        right++;
       }
       return maxlength;
    }
}








/*class Solution {
    public int characterReplacement(String s, int k) {
       
    HashMap<Character, Integer> map = new HashMap<>();
       int maxlength = 0;
       int left =0;
       int right =0 ;
       int maxfeq=0;
       while(right < s.length())
       {
           if(!map.containsKey(s.charAt(right)))
           {
            map.put(s.charAt(right), 1);
           }
           else
           {
            map.put(s.charAt(right), map.get(s.charAt(right))+1);
           }
         maxfeq = Math.max(maxfeq, map.get(s.charAt(right)));

        while((right-left+1) - maxfeq > k)
        {
           map.put(s.charAt(left), map.get(s.charAt(left))-1);
           if(map.get(s.charAt(left))==0)
           {
            map.remove(s.charAt(left));
           }
           maxfeq=0;
           for(char ch : map.keySet())
           {
            maxfeq = Math.max(maxfeq, map.get(ch));
           }
        left++;
        }
        if((right-left+1) - maxfeq <= k)
        {
          maxlength = Math.max(maxlength, right-left+1);
        }
        right++;
       }
       return maxlength;
    }
}*/


/*class Solution {
    public int characterReplacement(String s, int k) {
          
          int maxlength = 0;

        for(int i=0; i<s.length(); i++)
        {
            int hash[] = new int[26];
            int maxfeq = 0;
            for(int j=i; j<s.length(); j++)
            {
                  hash[s.charAt(j)- 'A']++;
                  maxfeq = Math.max(maxfeq, hash[s.charAt(j)-'A']);
                  int changes  = (j-i+1) - maxfeq;

                  if(changes<=k)
                  {
                    maxlength = Math.max(maxlength, j-i+1);
                  }
                  else
                  {
                    break;
                  }
            }
        }
        return maxlength;
    }
}*/