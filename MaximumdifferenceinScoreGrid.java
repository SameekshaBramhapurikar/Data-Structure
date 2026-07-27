//brute 
class Solution {
    public int maxScore(List<List<Integer>> grid) {
        int ans= Integer.MIN_VALUE;
        int row=grid.size();
        int col=grid.get(0).size();

        for(int sr=0;sr<row;sr++)
        {
            for (int sc=0;sc<col;sc++)
            {
                 for(int er=0;er<row;er++)
                {
                     for (int ec=0;ec<col;ec++)
                   {
                         if((er > sr || ec > sc)&& (er >=sr && ec >= sc))
                         {
                            
                             int score= grid.get(er).get(ec)-grid.get(sr).get(sc);
                             ans=Math.max(ans,score);
                         }
                   }
               }
            }
        }
        return ans;
    }
}
///optimal 
class Solution {
    public int maxScore(List<List<Integer>> grid) {
        int ans= Integer.MIN_VALUE;
        int n=grid.size();
        int m=grid.get(0).size();
        int[][] minVal= new int[n][m];


        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
              
                int current=grid.get(i).get(j);
                if(i==0 && j==0)
                {
                    minVal[i][j]=current;
                    continue;
                }
                int previousMin;
                if(i==0)
                {
                    previousMin=minVal[i][j-1];
                }
                else if(j==0)
                {
                    previousMin=minVal[i-1][j];
                }
                else 
                {
                      previousMin=Math.min(minVal[i-1][j],minVal[i][j-1]);
                }
                if(!(i==0 && j==0))
                {
                   ans=Math.max(ans,current- previousMin);
                    minVal[i][j] = Math.min(current, previousMin);
                }
            }
        }
        return ans;

    }
}
