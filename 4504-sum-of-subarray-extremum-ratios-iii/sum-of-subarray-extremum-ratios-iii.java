import java.util.*;
class Solution {
    public long extremumRatioSum(int[] nums) {
        int n = nums.length;
        long sum = 0;
        int i = 0;
        while(i < n) {
            int j = i;
            while (j<n && nums[j] == nums[i]) j++;
            int len = j - i;
            sum += (long) len * (len + 1) / 2;
            i = j;
        }
        return sum;
    }
}
