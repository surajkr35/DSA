class Solution {
    public long maxProduct(int[] nums) {
        long max1 = -1;
        long max2 = -1;

        for(int num : nums){
            num = Math.abs(num);

            if(num > max2){
                if(num >= max1){
                    max2 = max1;
                    max1 = num;
                }
                else {
                    max2 = num;
                }
            }
        }
        
        return max1 * max2 * 100000;
    }
}