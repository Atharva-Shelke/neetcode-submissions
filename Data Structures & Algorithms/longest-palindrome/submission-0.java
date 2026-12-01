class Solution {
    public int longestPalindrome(String s) {
        int[] ct=new int[256];
        for(char c:s.toCharArray()){
            ct[c]++;
        }

        int res=0;
        boolean odd=false;
        for(int i:ct){
            if(i%2==0){
                res+=i;
            }
            else{
                odd=true;
                res+=(i-1);
            }
        }

        if(odd){
            return res+1;
        }

        return res;
    }
}