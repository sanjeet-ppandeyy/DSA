import java.util.*;

class Solution {
    public boolean isAllZero(int[] freq){
        int n = freq.length;
        for(int i=0; i<n; i++) if(freq[i] != 0)return false;
        return true;
    }
    public List<Integer> findAnagrams(String s, String p) {
        int[] freq = new int[26];
        for(int i = 0; i < p.length(); i++) freq[p.charAt(i) - 'a']++;
        List<Integer> ans = new ArrayList<>();
        int i=0;
        int j=0;
        while(j<s.length()){
            freq[s.charAt(j) - 'a']--;
            if(j-i+1 == p.length()){
                if(isAllZero(freq)) ans.add(i);
                freq[s.charAt(i) - 'a']++;
                i++;
            }
            j++;
        }
        return ans;
    }
}