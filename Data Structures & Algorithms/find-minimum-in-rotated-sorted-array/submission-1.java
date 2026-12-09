class Solution {
    public int findMin(int[] nums) {
        int l=0,r=nums.length-1,n=nums.length-1,res=-1;
        while(l<=r){
            int m=l+((r-l)/2);
            
            if(nums[m]>nums[n]){
                l=m+1;
            }
            else{
                res=nums[m];
                r=m-1;
            }
        }
        return res;
    }
}
