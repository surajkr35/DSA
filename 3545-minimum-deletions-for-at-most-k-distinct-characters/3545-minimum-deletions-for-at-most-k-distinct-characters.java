
class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        int count = 0;
        int ans = 0;

        for(char ch : s.toCharArray()){
            freq[ch - 'a']++;
        }

        for(int f : freq){
            if(f > 0){
                count++;
            }
        }

        if(count <= k){
            return 0;
        }

        int d = count - k;

        while(d > 0){
            int min = Integer.MAX_VALUE;
            int idx = -1;

            for(int i = 0; i < 26; i++){
                if(freq[i] > 0 && freq[i] < min){
                    min = freq[i];
                    idx = i;
                }
            }

            ans += freq[idx];
            freq[idx] = 0;
            d--;
        }

        return ans;
    }
}
