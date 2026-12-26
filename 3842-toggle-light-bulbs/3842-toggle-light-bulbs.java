class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans = new ArrayList<>();

        for(int bulb : bulbs){
            if(ans.contains(bulb)){
                ans.remove(Integer.valueOf(bulb));
            }
            else {
                ans.add(bulb);
            }
        }
        Collections.sort(ans);

        return ans;
    }
}