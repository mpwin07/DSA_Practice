class Solution {
    public int maxSubArray(int[] nums) {
        int maxS = nums[0];
        int curr = 0;
        for(int n : nums){
            if (curr < 0) curr = 0;
            curr += n;
            maxS = Math.max(maxS, curr);
        }
        return maxS;
    }
}