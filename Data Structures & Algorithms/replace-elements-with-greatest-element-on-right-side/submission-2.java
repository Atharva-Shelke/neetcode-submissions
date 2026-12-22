class Solution {
    public int[] replaceElements(int[] arr) {
        int n = arr.length, mx=-1, temp=-1;
        for(int i=n-1;i>=0;i--){
            temp=arr[i];
            arr[i]=mx;
            mx=Math.max(mx,temp);
        }
        return arr;
    }
}