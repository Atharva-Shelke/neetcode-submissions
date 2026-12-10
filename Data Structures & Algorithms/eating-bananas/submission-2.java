class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int l=1,r=Arrays.stream(piles).max().getAsInt(),res=r;
        
        while(l<=r){
            int m=l+((r-l)/2);
            long reqHrs=findHours(piles,m);

            if(reqHrs>h){
                l=m+1;
            }
            else{
                res=m;
                r=m-1;
            }
        }
        return res;
    }

    private long findHours(int[] piles,int guess){
        long res=0;
        for(long p:piles){
            long t=p/guess;
            if(p%guess!=0){
                t++;
            }
            res+=t;
        }
        return res;
    }
}
