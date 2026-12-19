class Solution {
    public int countSubarrays(int[] nums) {
        int n = nums.length;
        Map<Integer, Integer> map = new HashMap<>();
        int ans = 0;

        for(int i = 0; i < n; i++){
            int cnt = map.getOrDefault(nums[i], 0);
            if(cnt > 0){
                ans++;
            }

            map.put(nums[i], cnt + 1);
        }
        
        return ans;
    }
}