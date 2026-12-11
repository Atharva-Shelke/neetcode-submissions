class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int l=0,r=matrix.length-1,row=-1;
        while(l<=r){
            int m=l+((r-l)/2);
            if(matrix[m][0]<=target){
                row=m;
                l=m+1;
            }else{
                r=m-1;
            }
        }

        if(row==-1){
            return false;
        }
        
        l=0;r=matrix[row].length-1;
        while(l<=r){
            int m=l+((r-l)/2);
            if(matrix[row][m]<target){
                l=m+1;
            }else if(matrix[row][m]>target){
                r=m-1;
            }
            else{
                return true;
            }
        }
        return false;
    }
}
