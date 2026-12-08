import java.util.*;
class Solution {
    public int helper(int i, int[][] arr, int[][] dp, int count) {
        if(i >= arr.length) return 0;
        if(count == 2) return 0;
        if(dp[i][count] != -1) return dp[i][count];
        int nextIdx = findIdx(i+1,arr,arr[i][1]);
        int take = arr[i][2] + helper(nextIdx,arr,dp,count+1);
        int skip = helper(i+1,arr,dp,count);
        return dp[i][count] = Math.max(take,skip);
    }

    public int findIdx(int i, int[][] arr, int val) {
        int lo = i;
        int hi = arr.length - 1;
        int idx = arr.length;
        while(lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if(arr[mid][0] > val) {
                idx = mid;
                hi = mid - 1;
            } else{
                lo = mid + 1;
            }
        }
        return idx;
    }

    public int maxTwoEvents(int[][] events) {
        int n = events.length;
        Arrays.sort(events, (a, b) -> Integer.compare(a[0], b[0]));
        int[][] dp = new int[n][2];
        for(int[] row : dp) Arrays.fill(row, -1);
        return helper(0, events, dp, 0);
    }
}
