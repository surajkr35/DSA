class Solution {
    public String decryptMessage(String s) {
        String[] arr = s.split(" ");
        int n = arr.length;
        StringBuilder sb = new StringBuilder();

        for(int i = 0; i < n; i++){
            int h = arr[i].indexOf('#');
            String w = arr[i].substring(0, h);
            int k = Integer.parseInt(arr[i].substring(h + 1)) % 26;

            for(int j = 0; j < w.length(); j++){
                int x = w.charAt(j) - 'a';
                x -= k;

                if(x < 0){
                    x += 26;
                }

                sb.append((char)(x + 'a'));
            }

            if(i < n - 1){
                sb.append(" ");
            }
        }
        
        return sb.toString();
    }
}