class Solution {
    public boolean isPalindrome(String s) {
        String ns = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        return isPal(ns,0,ns.length()-1); //recursion
    }

    boolean isPal(String ns, int i, int n){
        if(i>=n){
            return true;
        }
        if(ns.charAt(i)!=ns.charAt(n)){
            return false;
        }
        return isPal(ns,i+1,n-1);
    }
}
