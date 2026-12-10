class Solution {
    public int search(int[] nums, int target) {
        int n=nums.length-1,l=0,r=n,res=-1;
        while(l<=r){
            int m=l+((r-l)/2);
            if(nums[m]==target){
                return m;
            }

            if(nums[m]>nums[n]){ //1st part
                if(nums[m]<target){
                    l=m+1;
                }else{
                    if(target<nums[0]){
                        l=m+1;
                    }
                    else{
                        r=m-1;
                    }
                }
            }
            else{ //2nd part
                if(nums[m]>target){
                    r=m-1;
                }else{
                    if(target>nums[n]){
                        r=m-1;
                    }
                    else{
                        l=m+1;
                    }
                }
            }
        }
        return -1;
    }
}
