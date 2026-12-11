package com.tanky.hot100.matrix;

public class SearchA2DMatrixII {
    public boolean searchMatrix(int[][] matrix, int target) {
        // TODO：利用每行、每列升序的性质判断目标值是否存在。
       // throw new UnsupportedOperationException("待独立实现：240. 搜索二维矩阵 II");
       int m=matrix.length;
       int n=matrix[0].length;
       
       int x=0;
       int y=n-1;
       
       while(x>=0&&y>=0&&x<m&&y<n){
       
         if(matrix[x][y]==target){
           
            return true;
         
         }else if(matrix[x][y]<target){
         
           x++;
         
         }else {
            
            y--;
         
         }
       
       
       }
       
       return false;
       
    }
}
