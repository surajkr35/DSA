class Solution {
    public double extremumRatioSum(int[] nums) {
        int n = nums.length;
        double ans = 0;

        for(int i = 0; i < n; i++){
            int max = nums[i];
            int min = nums[i];

            for(int k = i; k < n; k++){
                max = Math.max(max, nums[k]);
                min = Math.min(min, nums[k]);

                ans += (double) max / min;
            }
        }

        
        return ans;
    }
}