class Solution {
    int[][][] dp;
    public int helper(int i,int count,int[] arr,int last){
        if (i == arr.length) return 0;
        if (dp[i][count][last+1] != -1) return dp[i][count][last+1];
        int skip = helper(i+1,count,arr,last);
        int take = 0;
        if(last == -1 || (last+arr[i]) % 2 == count){
            take = 1 + helper(i+1,count,arr,arr[i]%2);
        }
        return dp[i][count][last+1] = Math.max(skip,take);
    }
    public int maximumLength(int[] nums) {
        dp = new int[nums.length][2][3];
        for(int i=0; i<dp.length; i++){
            for(int j=0; j<dp[0].length; j++){
                Arrays.fill(dp[i][j],-1);
            }
        }
        return Math.max(helper(0,0,nums,-1),helper(0,1,nums,-1));
    }
}