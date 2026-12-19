class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = words.length;
        int idx = 0;

        for(int i = 0; i < n; i++){
            String word = words[i];

            for(char ch : word.toCharArray()){
                if(idx == s.length()){
                    return false;
                }
                if(s.charAt(idx++) != ch){
                    return false;
                }
            }

            if(idx == s.length()){
                return true;
            }
        }

        return idx == s.length();
    }
}