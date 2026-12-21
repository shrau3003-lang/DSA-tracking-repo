class Solution {
    public int countPrimes(int n) {
int arr[] = new int[n+1];

for(int i=2; i<n; i++)
{
   arr[i]=1;
}

for(int i=2; i*i<n; i++)
{
    if(arr[i]==1)
    {
        for(int j = i*i; j<=n; j+=i)
        {
            arr[j]=0;
        }
    }
}

int count=0;

for(int i=2; i<n; i++)
{
    if(arr[i]==1)
    {
        count++;
    }
}
return count;
    }
}




/*class Solution {
    public int countPrimes(int n) {
int arr[] = new int[n+1];

for(int i=2; i<n; i++)
{
   arr[i]=1;
}

for(int i=2; i<n; i++)
{
    if(arr[i]==1)
    {
        for(int j = 2*i; j<=n; j+=i)
        {
            arr[j]=0;
        }
    }
}

int count=0;

for(int i=2; i<n; i++)
{
    if(arr[i]==1)
    {
        count++;
    }
}
return count;
    }
}*/


/*class Solution {
    public int countPrimes(int n) {
        int count=0;
      for(int i=2; i<n; i++)
      {
             if(prime(i))
             {
                count++;
             }
      }
      return count;   
    }

    public boolean prime(int n)
    {
        if(n<=1)
        {
            return false;
        }
        for(int i=2; i*i<=n; i++)
        {
            if(n%i == 0)
            {
                return false;
            }
        }
        return true;
    }
}*/