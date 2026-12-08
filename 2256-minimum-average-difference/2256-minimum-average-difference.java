class Solution {
    public int minimumAverageDifference(int[] nums) {
        long total = 0, prefixSum = 0;

        for(int i = 0 ;i <nums.length; i++) {
            total += nums[i];
        }
        long lAvg = 0 , rAvg = 0, min = Long.MAX_VALUE;
        int idx = 0;

        for(int i = 0 ; i < nums.length; i++) {
            prefixSum += nums[i];

            lAvg = prefixSum / (i+1);

            rAvg = 0;
            if(i != nums.length - 1) {
                rAvg = (total - prefixSum) / (nums.length - i -1);
            } 

            long diff = Math.abs( lAvg - rAvg);

            if(diff < min) {
                min = diff;
                idx = i;
            }
        }
        return idx;
    }
}