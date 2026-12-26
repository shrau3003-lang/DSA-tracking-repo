
class Solution {
    public int numberOfSubstrings(String s) {

       int lastseen[] = {-1, -1, -1};
       int count=0; 
       for(int i=0; i<s.length(); i++)
       {
        lastseen[s.charAt(i)- 'a'] = i;
          if(lastseen[0]!=-1 && lastseen[1]!=-1 && lastseen[2]!=-1)
          {
            count = count + (1 + (Math.min(lastseen[0], Math.min(lastseen[1], lastseen[2]))));
          }
       }
       return count;
        }
    }


/*class Solution {
    public int numberOfSubstrings(String s) {
  
        int count=0;
        for(int i=0; i<s.length(); i++)
        {
            int hash[] = new int[3];
            for(int j=i; j<s.length(); j++)
            {
                if(s.charAt(j)=='a')
                {
                   hash[0]=1;
                }
                else
                if(s.charAt(j)=='b')
                {
                    hash[1]=1;
                }
               else
                {
                    hash[2]=1;
                }

                if(hash[0]==1 && hash[1]==1 && hash[2]==1)
                {
                    count = count + (s.length()-j);
                    break;
                } 
            }
        }
        return count;
    }
}*/



/*class Solution {
    public int numberOfSubstrings(String s) {
  
        int count=0;
        for(int i=0; i<s.length(); i++)
        {
            int hash[] = new int[3];
            for(int j=i; j<s.length(); j++)
            {
                if(s.charAt(j)=='a')
                {
                   hash[0]=1;
                }
                else
                if(s.charAt(j)=='b')
                {
                    hash[1]=1;
                }
               else
                {
                    hash[2]=1;
                }

                if(hash[0]==1 && hash[1]==1 && hash[2]==1)
                {
                    count++;
                } 
            }
        }
        return count;
    }
}*/