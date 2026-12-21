class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> comb = new ArrayList<>();
        int i = 0, n = nums.length,sum=0;
        combinations(nums,i,n,ans,comb,sum,target);
        return ans;
    }

    void combinations(int[] nums,int i,int n,List<List<Integer>> ans,List<Integer> comb,int sum,int target){
        if(i==n){
            if(sum==target){
                ans.add(new ArrayList<>(comb));
            }
            return;
        }

        combinations(nums,i+1,n,ans,comb,sum,target);

        if(nums[i]+sum<=target){
            sum+=nums[i];
            comb.add(nums[i]);
            combinations(nums,i,n,ans,comb,sum,target);
            sum-=nums[i];
            comb.remove(comb.size() - 1);
        }
        return;
    }
}
