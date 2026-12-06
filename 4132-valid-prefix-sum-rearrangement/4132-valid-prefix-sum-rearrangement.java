class Solution {
    public int[] rearrangeArray(int[] nums, long k) {
        int n = nums.length;
        Arrays.sort(nums);

        long sum = 0;
        int p  = -1;
        for(int i = 0; i < n; i++){
            sum += nums[i];
            if(sum == k){
                p = i;
                break;
            }
        }

        if(p == -1){
            return nums;
        }

        if(p == n - 1){
            return new int[0];
        }

        if(nums[n - 1] != nums[p]){
            int temp = nums[p];
            nums[p] = nums[n - 1];
            nums[n - 1] = temp;

            return nums;
        }

        if(nums[0] == nums[p]){
            return new int[0];
        }

        int temp = nums[0];
        nums[0] = nums[p + 1];
        nums[p + 1] = temp;

        return nums;
    }
}