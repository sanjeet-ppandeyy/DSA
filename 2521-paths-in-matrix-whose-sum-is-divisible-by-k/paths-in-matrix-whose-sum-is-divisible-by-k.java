class Solution {
    int mod = 1000000007;
    int[][][] dp;
    public int helper(int i, int j, int k, int sum, int[][] arr){
        if(i == arr.length-1 && j == arr[0].length-1){
            if((sum + arr[i][j] )% k == 0){
                return 1;
            }else return 0;
        }
        if(i >= arr.length || j >= arr[0].length) return 0;
        if(dp[i][j][sum] != -1) return dp[i][j][sum];
        return dp[i][j][sum] = (helper(i+1,j,k,(sum+arr[i][j]) % k,arr) + helper(i,j+1,k,(sum+arr[i][j]) % k,arr))%mod;
    }
    public int numberOfPaths(int[][] grid, int k) {
        dp = new int[grid.length][grid[0].length][k];
        for(int i=0; i<dp.length; i++){
            for(int j=0; j<dp[0].length; j++){
                Arrays.fill(dp[i][j],-1);
            }
        }
        return helper(0,0,k, 0, grid);
    }
}