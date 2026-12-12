import java.util.*;
class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        long[] arr = new long[n];
        for(int i=0; i<nums.length; i++) arr[i] = Math.abs(nums[i]);
        Arrays.sort(arr);
        long rep = 100000;
        return arr[n-2]*arr[n-1]*rep;
    }
}