class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        int a = numAdults;
        int c = numChildren + 1;
        int t = 0;

        while(c > 0){
            int cGet = Math.min(8, c);
            int aGet = Math.min(4, a);

            int left = 12 - cGet - aGet;

            int moreC = Math.min(left, c - cGet);
            cGet += moreC;
            left -= moreC;

            int moreA = Math.min(left, a - aGet);
            aGet += moreA;

            c -= cGet;
            a -= aGet;

            if(c == 0){
                return t;
            }

            t += 5;
        }
        return t;
    }
}