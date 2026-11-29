class Solution {
    public int findMirrorException(int[] nums) {
        int n = nums.length;
        Set<Integer> set = new HashSet<>();

        for(int num : nums){
            set.add(num);
        }

        for(int num : set){
            if(!set.contains(rev(num))){
                return num;
            }
        }
        
        return -1;
    }

    private int rev(int num){
        int rev = 0;

        while(num > 0){
            rev = rev * 10 + num % 10;
            num /= 10;
        }

        return rev;
    }
}