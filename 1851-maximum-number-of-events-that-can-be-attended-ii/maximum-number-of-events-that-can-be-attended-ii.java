class Solution {
    public int helper(int i,int k, int[][] arr,int count,int[][] dp){
        if(i >= arr.length || k == count) return 0;
        if(dp[i][count] != -1)  return dp[i][count];
        int nextIdx = findIdx(i+1,arr[i][1],arr);
        int take = arr[i][2] + helper(nextIdx,k,arr,count+1,dp);
        int skip = helper(i+1,k,arr,count,dp);
        return dp[i][count] = Math.max(take,skip);
    }
    public int findIdx(int i,int tar, int[][] arr){
        int lo = i;
        int hi = arr.length-1;
        int idx = arr.length;
        while(lo <= hi){
            int mid = lo + (hi-lo)/2;
            if(arr[mid][0] > tar){
                idx = mid;
                hi = mid-1;
            }else lo = mid + 1;
        }
        return idx;
    }
    public int maxValue(int[][] events, int k) {
        Arrays.sort(events,(a, b)->Integer.compare(a[0],b[0]));
        int[][] dp = new int[events.length][k+1];
        for(int[] x : dp) Arrays.fill(x,-1);
        return helper(0,k,events,0,dp);
    }
}