class Solution {
    public int longestPalindrome(String s) {
        Map<Character,Integer> ct=new HashMap<>();
        for(char c:s.toCharArray()){
            ct.put(c,ct.getOrDefault(c,0)+1);
        }

        int res=0;
        boolean odd=false;
        for(int value:ct.values()){
            if(value%2==0){
                res+=value;
            }
            else{
                res+=value-1;
                odd=true;
            }
        }
        if(odd){
            return res+1;
        }
        return res;
    }
}