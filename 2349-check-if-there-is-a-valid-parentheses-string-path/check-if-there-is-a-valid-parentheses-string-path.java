import java.util.*;
class Solution {
    Boolean[][][] dp;
    public boolean helper(int i,int j, int count,char[][] arr) {
        if(arr[i][j]=='(') count++;
        else count--;
        if(count < 0) return false;

        if(i==arr.length-1 && j==arr[0].length-1) return count == 0;
        if(dp[i][j][count] != null) return dp[i][j][count];
        boolean down = false;
        if(i+1 < arr.length) down = helper(i+1,j,count,arr);
        boolean right = false;
        if(j+1 < arr[0].length) right = helper(i,j+1,count,arr);
        return dp[i][j][count] = down || right;
    }
    public boolean hasValidPath(char[][] grid) {
        dp = new Boolean[grid.length][grid[0].length][101*2];
        return helper(0,0,0,grid);
    }
}