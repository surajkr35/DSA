class Solution {
    public int longestArithmetic(int[] nums){
        int ans = solve(nums);

        reverse(nums);

        return Math.max(ans, solve(nums));
    }

    private int solve(int[] nums){
        int n = nums.length;

        int max = 2;
        int diff = nums[1] - nums[0];
        int left = 0;

        for(int right = 2; right < n; right++){

            if(nums[right] - nums[right - 1] == diff){
                max = Math.max(max, right - left + 1);
                continue;
            }

            int temp = right;
            int val = nums[right - 1] + diff;

            while(temp + 1 < n && nums[temp + 1] - val == diff){
                val = nums[++temp];
            }

            max = Math.max(max, temp - left + 1);

            left = right - 1;
            diff = nums[right] - nums[right - 1];
        }

        return max;
    }

    private void reverse(int[] nums) {
        int i = 0;
        int j = nums.length - 1;

        while(i < j){
            int temp = nums[i];
            nums[i++] = nums[j];
            nums[j--] = temp;
        }
    }
}


// class Solution {
//     public int longestArithmetic(int[] nums) {
//         int n = nums.length;

//         if (n <= 2) return n;

//         int[] left = new int[n];
//         int[] right = new int[n];

//         left[0] = 1;
//         left[1] = 2;

//         for(int i = 2; i < n; i++){
//             if(nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]){
//                 left[i] = left[i - 1] + 1;
//             }
//             else{
//                 left[i] = 2;
//             }
//         }

//         right[n - 1] = 1;
//         right[n - 2] = 2;

//         for(int i = n - 3; i >= 0; i--){
//             if(nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]){
//                 right[i] = right[i + 1] + 1;
//             }
//             else{
//                 right[i] = 2;
//             }
//         }

//         int ans = Math.max(left[n - 2], right[1]) + 1;

//         for(int i = 1; i < n - 1; i++){
//             int cur = Math.max(left[i - 1], right[i + 1]) + 1;
//             long diff = (long) nums[i + 1] - nums[i - 1];

//             if(diff % 2 == 0){
//                 diff /= 2;

//                 int l = 1;
//                 int r = 1;

//                 if(i > 1 && (long) nums[i - 1] - nums[i - 2] == diff){
//                     l = left[i - 1];
//                 }

//                 if(i + 2 < n && (long) nums[i + 2] - nums[i + 1] == diff){
//                     r = right[i + 1];
//                 }

//                 cur = Math.max(cur, l + r + 1);
//             }

//             ans = Math.max(ans, cur);
//         }

//         return ans;
//     }
// }