import java.util.Arrays;

class Solution {
    public int helper(int i, int[] arr, int k, int[] dp){
        if(i >= arr.length) return 0;
        if(dp[i] != -1) return dp[i];
        int ans = 0;
        int currMax = -1;
        for(int j=i; j<arr.length && j-i+1<=k ; j++){
            currMax = Math.max(currMax, arr[j]);
            ans = Math.max(ans,((j-i+1)*currMax) + helper(j+1, arr, k,dp));
        }
        return dp[i] = ans;
    }
    public int maxSumAfterPartitioning(int[] arr, int k) {
        int[] dp = new int[arr.length];
        Arrays.fill(dp, -1);
        return helper(0, arr, k,dp);
    }
}