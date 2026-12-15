class Solution {
    public int numTilePossibilities(String tiles) {
        int ans = 0;
        int[] freq = new int[26];

        for(char ch : tiles.toCharArray()){
            freq[ch - 'A']++;
        }

        ans = helper(freq);

        return ans;
    }

    private int helper(int[] freq){
        int count = 0;
        for(int i = 0; i < 26; i++){
            if(freq[i] == 0){
                continue;
            }

            count++;
            freq[i]--;

            count += helper(freq);

            freq[i]++;
        }
        return count;
    }
}