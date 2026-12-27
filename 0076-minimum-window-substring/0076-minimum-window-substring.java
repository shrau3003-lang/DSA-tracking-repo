class Solution {
    public String minWindow(String s, String t) {

        int n = s.length();
        int m = t.length();

        if (m > n) {
            return "";
        }

        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < m; i++) {
            map.put(t.charAt(i), map.getOrDefault(t.charAt(i), 0) + 1);
        }

        int left = 0;
        int right = 0;
        int count = 0;

        int startInd = -1;
        int minlength = Integer.MAX_VALUE;

        while (right < n) {

            if (map.containsKey(s.charAt(right))) {

                if (map.get(s.charAt(right)) > 0) {
                    count++;
                }

                map.put(s.charAt(right), map.get(s.charAt(right)) - 1);
            }

            while (count == m) {

                if (right - left + 1 < minlength) {
                    minlength = right - left + 1;
                    startInd = left;
                }

                if (map.containsKey(s.charAt(left))) {

                    map.put(s.charAt(left), map.get(s.charAt(left)) + 1);

                    if (map.get(s.charAt(left)) > 0) {
                        count--;
                    }
                }

                left++;
            }

            right++;
        }

        if (startInd == -1) {
            return "";
        }

        return s.substring(startInd, startInd + minlength);
    }
}




/*class Solution {
    public String minWindow(String s, String t) {

    int n = s.length(); 
    int m = t.length();

    if (m > n) {
            return "";
        }

   
    int startInd = -1;
    int minlength = Integer.MAX_VALUE;
     for(int i=0; i<n; i++)
     {
       HashMap<Character, Integer> map = new HashMap<>();
       for(int j=0; j<m; j++)
       {
         if(!map.containsKey(t.charAt(j)))
         {
            map.put(t.charAt(j),1);
         }
         else
         {
            map.put(t.charAt(j), map.get(t.charAt(j))+1);
         }
       }
        int count = 0;
       for(int j=i; j<n; j++)
       {
        if(map.containsKey(s.charAt(j)) &&  map.get(s.charAt(j))>0)
        {
            count = count +1;
             if (map.containsKey(s.charAt(j)))
              {
            map.put(s.charAt(j), map.get(s.charAt(j))-1);
              }
        }
        if(count==m)
        {
           if (j - i + 1 < minlength)
            {
                        minlength = j - i + 1;
                        startInd = i;
            }
                    break;
        }
       }
     }
      if (startInd == -1) {
            return "";
        }
   return s.substring(startInd, startInd + minlength);
    }
}*/