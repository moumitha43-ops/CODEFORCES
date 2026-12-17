class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int lo = 0;
        int hi = (matrix.length*matrix[0].length)-1;
        int col_len = matrix[0].length;
        int ans = 0,mid=0;
        while(lo<=hi){
            mid = (lo+hi) / 2;
            int row=mid/col_len;
            int col = mid%col_len;
            if(matrix[row][col]==target)return true;
            if(matrix[row][col]<target){
                lo=mid+1;
            }else{
                hi=mid-1;
            }
        }
        return false;

    }
}