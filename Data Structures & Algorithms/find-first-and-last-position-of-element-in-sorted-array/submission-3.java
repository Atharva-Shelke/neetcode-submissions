class Solution {
    public int[] searchRange(int[] nums, int target) {
        int l=0,h=nums.length-1,min=100000,max=-1;
        if(h==0){
            if(nums[h]==target){
                min=0;
                max=0;
            }
            return new int[]{min!=0?-1:min,max};
        }

        while(l<=h){
            int m=l+((h-l)/2);

            if(nums[m]<target){
                l=m+1;
            }
            else if(nums[m]>target){
                h=m-1;
            }
            else{
                min=Math.min(min,m);
                max=Math.max(max,m);

                if(nums[l]<=target){

                    if(nums[l]==target){
                        min=Math.min(min,l);
                    }
                    l++;
                }
                
                if(nums[h]>=target){
                    if(nums[h]==target){
                        max=Math.max(max,h);
                    }
                    h--;
                }
            }
        }
        return new int[]{min==100000?-1:min,max};
    }
}