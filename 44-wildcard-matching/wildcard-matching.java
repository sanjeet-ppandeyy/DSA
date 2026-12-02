class Solution {
    public boolean helper(int i, int j, String s1, String s2,Boolean[][] dp) {
        int m = s1.length();
        int n = s2.length();
        if(i == m && j == n) return true;
        if(j==n && i != m) return false;
        if(i == m){
            for(int k=j; k<n; k++){
                if(s2.charAt(k) != '*') return false;
            }
            return true;
        }
        if(dp[i][j] != null) return dp[i][j];
        if(s2.charAt(j) == '?' || s1.charAt(i) == s2.charAt(j)) return dp[i][j] = helper(i+1,j+1,s1,s2,dp);
        if(s2.charAt(j) == '*') {
            boolean empty =  helper(i,j+1,s1,s2,dp);
            boolean take = helper(i+1,j,s1,s2,dp);
            return dp[i][j] = empty || take;
        }
        return false;
    }
    public boolean isMatch(String s, String p) {
        Boolean[][] dp = new Boolean[s.length()][p.length()];
        return helper(0,0,s,p,dp);
    }
}