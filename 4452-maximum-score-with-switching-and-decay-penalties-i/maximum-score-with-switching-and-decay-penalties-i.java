import java.util.*;
class Solution {
    static long[][][] dp;
    public long solve(int i,int s,int k,int[][] events,int[][] transitionCost,int[] decay){
        int n = events.length;
        if(i==n-1) return events[i][s];
        if(dp[i][s][k] != Long.MIN_VALUE) return dp[i][s][k];
        long ans = -(long) decay[s] * k + solve(i+1,s,k+1,events,transitionCost,decay);
        for(int j=0; j<3; j++){
            if(j==s) continue;
            ans = Math.max(ans,-(long) transitionCost[s][j] + solve(i+1,j,1,events,transitionCost,decay));
        }
        return dp[i][s][k] = events[i][s] + ans;
    }
    public long maxScore(int[][] events, int[][] transitionCost, int[] decay) {
        int n = events.length;
        long ans = Long.MIN_VALUE;
        dp = new long[n][3][n+1];
        for(int i=0; i<dp.length; i++){
            for(int j=0; j<3; j++) Arrays.fill(dp[i][j],Long.MIN_VALUE);
        }
        for(int i=0; i<3; i++){
            ans = Math.max(ans,solve(0,i,1,events,transitionCost,decay));
        }
        return ans;
    }
}