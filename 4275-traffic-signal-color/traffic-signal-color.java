class Solution {
    public String trafficSignal(int n) {
        if(n==0) return "Green";
        else if(n == 30) return "Orange";
        else if(n > 30 && n <= 90) return "Red";
        else return "Invalid";
    }
}