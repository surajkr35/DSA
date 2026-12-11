class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if(n > m){
            return false;
        }
        
        int[] pre = new int[n];
        int[] suf = new int[n];

        Arrays.fill(pre, -1);
        Arrays.fill(suf, -1);

        int j = 0;

        for(int i = 0; i < n; i++){
            while(j < m && s.charAt(i) != t.charAt(j)){
                j++;
            }

            if(j == m) break;

            pre[i] = j++;
        }

        if(pre[n - 1] != -1) {
            return true;
        }

        if(n == 1){
            return m >= 1;
        } 

        j = m - 1;

        for(int i = n - 1; i >= 0; i--){
            while(j >= 0 && s.charAt(i) != t.charAt(j)){
                j--;
            }

            if(j < 0) break;

            suf[i] = j--;
        }

        if(suf[1] != -1 && suf[1] > 0){
            return true;
        }

        if(pre[n - 2] != -1 && pre[n - 2] < m - 1){
            return true;
        }

        for(int i = 1; i < n - 1; i++){
            if(pre[i - 1] != -1 && suf[i + 1] != -1 && pre[i - 1] + 1 < suf[i + 1]){
                return true;
            }
        }

        return false;
    }
}