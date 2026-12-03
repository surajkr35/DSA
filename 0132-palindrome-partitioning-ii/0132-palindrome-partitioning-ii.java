    // ~ Recursion + Memoization 

// class Solution {
//     public int minCut(String s) {
//         int n = s.length();
//         int[] dp = new int[n];
//         Arrays.fill(dp, - 1);

//         return helper(s, 0, dp) - 1;
//     }

//     private int helper(String s, int i, int[] dp){
//         if(i == s.length()){
//             return 0;
//         }
//         int minCost = Integer.MAX_VALUE;

//         if(dp[i] != -1){
//             return dp[i];
//         }

//         for(int j = i; j < s.length(); j++){
//             if(isPalindrome(s, i, j)){
//                 int cost = 1 + helper(s, j + 1, dp);
//                 minCost = Math.min(minCost, cost);
//             }
//         }

//         return dp[i] = minCost;
//     }

//     private boolean isPalindrome(String s, int i, int j){
//         while(i < j){
//             if(s.charAt(i) != s.charAt(j)){
//                 return false;
//             }
//             i++;
//             j--;
//         }

//         return true;
//     }
// }

    // ~  Tabulation (DP)

class Solution {
    public int minCut(String s) {
        int n = s.length();
        int[] dp = new int[n + 1];
        Arrays.fill(dp, - 1);

        dp[n] = 0;

        for(int i = n - 1; i >= 0; i--){
            int minCost = Integer.MAX_VALUE;

            for(int j = i; j < n; j++){
                if(isPalindrome(s, i, j)){
                    int cost = 1 + dp[j + 1];
                    minCost = Math.min(minCost, cost);
                }
            }
            dp[i] = minCost;
        }

        return dp[0] - 1;
    }

    private boolean isPalindrome(String s, int i, int j){
        while(i < j){
            if(s.charAt(i) != s.charAt(j)){
                return false;
            }
            i++;
            j--;
        }

        return true;
    }
}