package com.tanky.hot100.matrix;

public class RotateImage {
    public void rotate(int[][] matrix) {
        // TODO：将方阵顺时针旋转90度，原地修改，不能借助另一个矩阵。
        int m=matrix.length;
        int n=matrix[0].length;
        
        for(int i=0;i<m;i++){
        
           for(int j=i+1;j<n;j++){
           
             int tmp=matrix[i][j];
             matrix[i][j]=matrix[j][i];
             matrix[j][i]=tmp;
           
           }
        
        }
        
        
        for(int i=0;i<m;i++){
        
           for(int j=0;j<n/2;j++){
           
             int tmp=matrix[i][j];
             matrix[i][j]=matrix[i][n - 1 - j];
             matrix[i][n - 1 - j]=tmp;
           
           }
        
        }
        
        
        
        
    }
}
