class Solution {
    public long countPairs(int[] nums, int d) {
        int n = nums.length;
        long ans = 0;

        Map<Integer, Integer> map = new HashMap<>();

        for(int j = d; j < n; j++) {
            int sum = digSum(nums[j - d]);
            map.put(sum, map.getOrDefault(sum, 0) + 1);

            int curr = digSum(nums[j]);
            
            ans += map.getOrDefault(curr, 0);
        }

        return ans;
    }

    private int digSum(int n) {
        int sum = 0;

        while(n > 0) {
            sum += n % 10;
            n /= 10;
        }

        return sum;
    }
}