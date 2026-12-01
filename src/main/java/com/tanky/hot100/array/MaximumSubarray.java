package com.tanky.hot100.array;

public class MaximumSubarray {
    public int maxSubArray(int[] nums) {
        // TODO：子数组必须连续且非空，返回最大和。
        //throw new UnsupportedOperationException("待独立实现：53. 最大子数组和");
        
        int current=nums[0];
        int best=nums[0];
        
        for(int i=1;i<nums.length;i++){
        
          if(current<0){
            current=nums[i];
          }else{
            current=current+nums[i];
          }
          best=Math.max(best,current);
        }
        
        return best;
        
    }
}
