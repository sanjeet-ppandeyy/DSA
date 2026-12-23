class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int[] freq = new int[26];
        for(int i=0; i<chars.length(); i++){
            freq[chars.charAt(i)-'a'] = limits[i];
        }
        int ans = 0;
        for(int i=0; i<word.length(); i++){
            int idx = word.charAt(i) - 'a';
            if(freq[idx]>0){
                ans++;
                freq[idx]--;
            }
        }
        return ans;
    }
}