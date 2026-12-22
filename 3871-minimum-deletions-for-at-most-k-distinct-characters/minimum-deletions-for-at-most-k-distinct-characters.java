import java.util.*;
class Solution {
    public int minDeletion(String s, int k) {
        Map<Character,Integer> map = new HashMap<>();
        for(int i=0; i<s.length(); i++) {
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        }
        if(map.size() == k) return 0;
        List<Integer> freq = new ArrayList<>();
        for(int x : map.values()) freq.add(x);
        Collections.sort(freq);
        int ans = 0;
        int delete = map.size() - k;
        for(int i=0; i<delete; i++) ans += freq.get(i);
        return ans;
    }
}

