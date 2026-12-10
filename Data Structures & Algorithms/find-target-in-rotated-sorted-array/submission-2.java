class Solution {
    public int search(int[] nums, int target) {
        int n=nums.length-1,l=0,r=n,part=findPart(nums,n,l,r),res=-1;
        boolean low=target<=nums[n];
        if(low){
            l=part;
            r=n;
        }
        else{
            l=0;
            r=part-1;
        }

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
                break;
            }
        }
        return res;
    }

    private int findPart(int[] nums, int n, int l, int r){
        int part=-1;
        while(l<=r){
            int m=l+((r-l)/2);
            if(nums[m]>nums[n]){
                l=m+1;
            }
            else{
                part=m;
                r=m-1;
            }
        }
        return part;
    }
}
