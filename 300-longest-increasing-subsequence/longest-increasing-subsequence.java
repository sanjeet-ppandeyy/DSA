import java.util.*;
class Solution {
    public int LCS(int i, int j, int[] arr1, int[] arr2,int[][] dp) {
        if(i >= arr1.length || j >= arr2.length) return 0;
        if(dp[i][j] != -1) return dp[i][j];
        if(arr1[i] == arr2[j]) return dp[i][j] = 1 + LCS(i+1,j+1,arr1,arr2,dp);
        else return dp[i][j] =  Math.max(LCS(i+1,j,arr1,arr2,dp),LCS(i,j+1,arr1,arr2,dp));
    }
    public int lengthOfLIS(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int x : nums) set.add(x);
        int[] arr = new int[set.size()];
        int k = 0;
        for(int x : set) {
            arr[k++] = x;
        }
        Arrays.sort(arr);
        int[][] dp = new int[nums.length][arr.length];
        for(int[] x : dp)  Arrays.fill(x, -1);
        return LCS(0,0,nums,arr,dp);
    }
}