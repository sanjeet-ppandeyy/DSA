import java.util.*;
class Solution {
    public int helper(int i,int[][] arr,int[] dp){
        if(i >= arr.length) return 0;
        if(dp[i] != -1) return dp[i];
        int nextIdx = findIdx(i+1,arr,arr[i][1]);
        int take = arr[i][2] + helper(nextIdx,arr,dp);
        int skip = helper(i+1,arr,dp);
        return dp[i] = Math.max(take,skip);
    }
    public int findIdx(int i,int[][] arr,int val){
        int lo = i;
        int hi = arr.length-1;
        int idx = arr.length;
        while(lo <= hi){
            int mid = lo + (hi-lo)/2;
            if(arr[mid][0] >= val){
                idx = mid;
                hi = mid - 1;
            }else lo = mid + 1;
        }
        return idx;
    }
    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        int n = startTime.length;
        int[][] arr = new int[n][3];
        for(int i=0; i<arr.length; i++){
            arr[i][0] = startTime[i];
            arr[i][1] = endTime[i];
            arr[i][2] = profit[i];
        }
        Arrays.sort(arr,(a,b)->(Integer.compare(a[0],b[0])));
        int[] dp = new int[n];
        Arrays.fill(dp,-1);
        return helper(0,arr,dp);
    }
}