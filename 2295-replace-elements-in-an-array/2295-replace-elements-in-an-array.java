class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        Map<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < n; i++){
            map.put(nums[i], i);
        }

        for(int[] op : operations){
            int prev = op[0];
            int upd = op[1];

            int idx = map.get(prev);
            nums[idx] = upd;
            
            map.remove(prev);
            map.put(upd, idx);
        }
        
        return nums;
    }
}