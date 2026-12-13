import java.util.*;
class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder();
        sb.append(s.charAt(0));
        for(int i=1; i<n; i++){
            char ch = s.charAt(i);
            if(ch >= '0' && ch <= '9'){
                int ele = s.charAt(i-1)+ (ch-'0');
                sb.append((char)ele);
            }else sb.append(ch);
        }
        return sb.toString();
    }
}