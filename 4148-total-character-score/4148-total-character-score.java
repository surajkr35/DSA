class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int n = limits.length;
        int ans = 0;
        int[] freq = new int[26];

        for(char ch : word.toCharArray()){
            freq[ch - 'a']++;
        }

        for(int i = 0; i < n; i++){
            int ch = chars.charAt(i);
            int lim = limits[i];

            if(freq[ch - 'a'] <= lim){
                ans += freq[ch - 'a'];
            }
            else {
                ans += lim;
            }
        }

        return ans;
    }
}