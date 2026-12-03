class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> ans = new ArrayList<>();
        List<String> part = new ArrayList<>();

        helper(s, ans, part);

        return ans;
        
    }
    private void helper(String s, List<List<String>> ans, List<String> part){
        if(s.length() == 0){
            ans.add(new ArrayList(part));
            return;
        }

        for(int i = 0; i < s.length(); i++){
            String sub = s.substring(0, i + 1);
            if(isPalindrome(sub)){
                part.add(sub);
                helper(s.substring(i + 1), ans, part); 
                part.remove(part.size() - 1);
            }
        }
    }

    private boolean isPalindrome(String s){
        int left = 0;
        int right = s.length() - 1;

        while(left < right){
            if(s.charAt(left) != s.charAt(right)){
                return false;
            }
            left++;
            right--;
        }

        return true;
    }
}