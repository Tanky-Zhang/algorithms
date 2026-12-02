package com.tanky.hot100.array;

public class ProductOfArrayExceptSelf {
    public int[] productExceptSelf(int[] nums) {
        // TODO：不能使用除法，目标时间 O(n)。
        //throw new UnsupportedOperationException("待独立实现：238. 除了自身以外数组的乘积");
        
        int n=nums.length;
        
        int[] left=new int[n];
        
        left[0]=1;
        
        int[] right=new int[n];
        
        right[n-1]=1;
        
        for(int i=0;i<n-1;i++){
          left[i+1]=left[i]*nums[i];
        }
        
        for(int i=n-2;i>=0;i--){
          //right[n-i]=right[n-i-1]*nums[i];
          right[i] = right[i + 1] * nums[i + 1];
        }
        
        int[] res=new int[n];
        
        for(int i=0;i<n;i++ ){
         
         res[i]=left[i]*right[i];
        
        }
        
        return res;
        
    }
}
