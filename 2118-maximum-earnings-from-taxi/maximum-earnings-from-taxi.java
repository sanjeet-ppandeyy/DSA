import java.util.*;
class Solution {
    public long helper(int i,int[][] arr,long[] dp){
        if(i >= arr.length) return 0;
        if(dp[i] != -1) return dp[i];
        int nextIdx = findIdx(i+1,arr,arr[i][1]);
        long take = arr[i][2] + arr[i][1] - arr[i][0] + helper(nextIdx,arr,dp);
        long skip = helper(i+1,arr,dp);
        return dp[i] = Math.max(take,skip);
    }
    public int findIdx(int i,int[][] arr,int val){
        int idx = arr.length;
        for(int j=i; j<arr.length;j++){
            if(arr[j][0] >= val){
                idx = j;
                break;
            }
        }
        return idx;
    }
    public long maxTaxiEarnings(int n, int[][] rides) {
        Arrays.sort(rides, (a,b)-> Integer.compare(a[0],b[0]));
        long[] dp = new long[rides.length];
        Arrays.fill(dp,-1);
        return helper(0,rides,dp);
    }
}