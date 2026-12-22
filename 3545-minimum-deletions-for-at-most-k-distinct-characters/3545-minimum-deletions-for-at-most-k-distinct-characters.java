class Solution {
    public int minDeletion(String s, int k) {
        int n = s.length();
        int count = 0;
        int ans = 0;
        int[] freq = new int[26];

        for(char ch : s.toCharArray()){
            freq[ch - 'a']++;
        }

        for(int i = 0; i < 26; i++){
            if(freq[i] > 0){
                count++;
            }
        }
        int d = count - k;
        
        if(d <= 0){
            return 0;
        }

        Arrays.sort(freq);
            
        for(int i = 0; i < 26 && d > 0; i++){
            if(freq[i] > 0){
                ans += freq[i];
                d--;
            }
        }
        
        return ans;
    }
}