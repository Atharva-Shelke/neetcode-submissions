class Solution {
    public int[] replaceElements(int[] arr) {
        for(int i=0;i<arr.length;i++){
            int j = 0;
            for(int k=i+1;k<arr.length;k++){
                j=Math.max(j,arr[k]);
            }
            arr[i]=j;
        }
        arr[arr.length-1]=-1;
        return arr;

    }
}