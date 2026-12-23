import java.util.*;
class Solution {
    public int uniqueLetterString(String s) {
        int n = s.length();
        int[] prev = new int[26];
        int[] last = new int[26];
        Arrays.fill(prev,-1);
        Arrays.fill(last,-1);

        int ans = 0;
        for(int i = 0; i <= n; i++) {
            if(i == n) {
                for(int ch = 0; ch < 26; ch++) {
                    if(last[ch] != -1) ans += (last[ch]-prev[ch]) * (n-last[ch]);
                }
            } else {
                int ch = s.charAt(i) - 'A';
                if(last[ch] != -1) ans += (last[ch] - prev[ch])*(i - last[ch]);
                prev[ch] = last[ch];
                last[ch] = i;
            }
        }

        return (int) ans;
    }
}
