class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans = new ArrayList<>();
        boolean[] check = new boolean[101];

        for(int bulb : bulbs){
            check[bulb] = !check[bulb];
        }

        for(int i = 1; i < 101; i++){
            if(check[i]){
                ans.add(i);
            }
        }
        
        return ans;
    }
}