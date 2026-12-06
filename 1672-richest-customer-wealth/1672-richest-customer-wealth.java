class Solution {
    public int maximumWealth(int[][] accounts) {
        int max = 0;
        for(int i=0;i<accounts.length;i++)
        {
            int sum = 0;
            int [] temp = accounts[i];
            for(int j=0;j<temp.length;j++)
            {
                sum+=temp[j];
            }
            if(sum>=max)
            {
                max = sum ;
            }
        }
        return max;
        
    }
}