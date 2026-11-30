class Solution {
    public int[] findMissingAndRepeatedValues(int[][] grid) {   
          int  n= grid.length;
          int[] as=new int[2];
          int[] arr =new int[n*n];
          for (int i=0;i<n;i++){
            for(int j=0;j<grid[i].length;j++)
            arr[i*n+j]=grid[i][j];
          }
          Arrays.sort(arr);
          int repeated=-1;

          for(int i=0;i<n*n-1;i++){
            if(arr[i]==arr[i+1]){
                repeated=arr[i];
            }
          } 
          int b=0;
          int a=1;
          for(int j=0;j<n*n;j++){
            if(arr[j]==a){
                a++;
            }
          }
          b=a;
          return  new int[]{repeated,b};
    }
}