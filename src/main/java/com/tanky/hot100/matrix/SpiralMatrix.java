package com.tanky.hot100.matrix;

import java.util.List;

import java.util.ArrayList;

public class SpiralMatrix {
    public List<Integer> spiralOrder(int[][] matrix) {
        // TODO：从左上角开始，按顺时针螺旋顺序返回全部元素，不能重复或遗漏。
        //throw new UnsupportedOperationException("待独立实现：54. 螺旋矩阵");
        int top=0;
        int bottom=matrix.length-1;
        int left=0;
        int right=matrix[0].length-1;
        
        List<Integer> res=new ArrayList<>();
        
        while(top<=bottom&&left<=right){
        
          //向右走
          for(int i=left;i<=right;i++){
              res.add(matrix[top][i]);
          }
          top++;
          if(top>bottom){
            break;
          }
          
          //向下走
          for(int j=top;j<=bottom;j++){
              res.add(matrix[j][right]);
          }
          right--;
          if(left>right){
            break;
          }
          
          //向左走
          for(int k=right;k>=left;k--){
              res.add(matrix[bottom][k]);
          }
          bottom--;
          if(top>bottom){
            break;
          }
          
          //向上走
          for(int l=bottom;l>=top;l--){
              res.add(matrix[l][left]);
          }
          left++;
          if(left>right){
            break;
          }
        
        }
        
        return res;
        
        
    }
}
