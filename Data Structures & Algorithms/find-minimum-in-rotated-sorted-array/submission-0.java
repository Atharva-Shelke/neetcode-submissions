class Solution {
    public int findMin(int[] nums) {
        int res=1001;
        for(int n:nums){
            res=Math.min(res,n);
        }
        return res;
    }
}
