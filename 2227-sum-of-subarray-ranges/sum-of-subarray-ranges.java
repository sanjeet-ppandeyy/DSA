import java.util.*;
class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long sum = 0;
        for(int i=1; i<n; i++){
            long max = nums[i];
            long min = nums[i];
            for(int j=i-1; j>=0; j--){
                max = Math.max(max,nums[j]);
                min = Math.min(min,nums[j]);
                sum += (max-min);
            }
        }
        return sum;
    }
}