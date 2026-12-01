package com.tanky.hot100.array;
import java.util.*;

public class MergeIntervals {
    public int[][] merge(int[][] intervals) {
        // TODO：合并重叠闭区间，返回互不重叠且覆盖相同范围的区间数组。
        //throw new UnsupportedOperationException("待独立实现：56. 合并区间");
        List<int[]>  resList=new ArrayList<>();
        
        Arrays.sort(intervals,	new Comparator<int[]>() {
        
          public int compare(int[] a, int[] b){
          
            return a[0]-b[0];
          
          }
        
        });
        
        /**
        按起点升序排序。
        用结果列表保存已经处理的区间。
        每个新区间与结果列表的最后一个区间比较：重叠则扩展终点，不重叠则加入列表。
        最后转成 int[][] 返回
        */
        
        int m=intervals.length;
        
        for(int i=0;i<m;i++){
        
          if(resList.isEmpty()){
            resList.add(intervals[i]);
          }else{
            
            int[] current=resList.get(resList.size()-1);
            
            if(current[1]>=intervals[i][0]&&current[1]>=intervals[i][1]){
              continue;
            }else if(current[1]>=intervals[i][0]&&current[1]<intervals[i][1]){
              current[1]=intervals[i][1];
            }else {
              resList.add(intervals[i]);
            }
          
          }
        
        }
        
        int[][] ans=resList.toArray(new int[resList.size()][]);
        
        return ans;
    }
}
