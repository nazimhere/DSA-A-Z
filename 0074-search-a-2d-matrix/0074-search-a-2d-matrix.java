class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        
         int s=0;
         int e=rows*cols-1;
        
         while(s<=e){
             int m=(s+e)/2;

              int row = m / cols;
            int col = m % cols;
            int value = matrix[row][col];

             if(value==target){
                return true;
            }
            
            if(value>target){
                e=m-1;
            }
            else{
                s=m+1;
            }
         }
         return false;
    }

}