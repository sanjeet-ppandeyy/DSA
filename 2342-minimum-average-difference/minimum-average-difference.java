class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] arr = new long[n];
        arr[0] = nums[0];
        for(int i = 1; i < n; i++) arr[i] = arr[i-1] + nums[i];
        
        long ans = Long.MAX_VALUE;
        int index = 0;
        for(int i = 0; i < n; i++) {
            long first = arr[i]/(i + 1);
            long second = 0;
            if(i != n-1) second = (arr[n-1] - arr[i]) / (n-i-1);
            long avg = Math.abs(first - second);
            if (avg < ans) {
                ans = avg;
                index = i;
            }
        }
        return index;
    }
}
