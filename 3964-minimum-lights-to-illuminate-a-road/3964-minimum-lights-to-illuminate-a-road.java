class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for(int i = 0; i < n; i++){
            int v = lights[i];

            if(v > 0){
                int l = Math.max(0, i - v);
                int r = Math.min(n - 1, i + v);
                diff[l]++;
                diff[r + 1]--;
            }
        }

        int ans = 0;
        int cover = 0;

        for(int i = 0; i < n; i++){
            cover += diff[i];
            if(cover == 0){
                ans++;
                cover++;
                diff[Math.min(n, i + 3)]--;
            }
        }

        return ans;
    }
}