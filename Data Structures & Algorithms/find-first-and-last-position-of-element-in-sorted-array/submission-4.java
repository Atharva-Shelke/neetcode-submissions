class Solution {
    public int[] searchRange(int[] nums, int target) {
        int left = binarySearch(nums,target,true);
        int right = binarySearch(nums,target,false);
        return new int[]{left,right};
    }

    private int binarySearch(int[] nums, int target, boolean left){
        int l=0,r=nums.length-1,res=-1;

        while(l<=r){
            int m=l+((r-l)/2);

            if(nums[m]<target){
                l=m+1;
            }
            else if(nums[m]>target){
                r=m-1;
            }
            else{
                res=m;
                if(left){
                    r=m-1;
                }
                else{
                    l=m+1;
                }
            }
        }
        return res;
    }
}