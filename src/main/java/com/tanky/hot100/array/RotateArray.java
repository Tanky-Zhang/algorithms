package com.tanky.hot100.array;

public class RotateArray {
    public void rotate(int[] nums, int k) {
        // TODO：向右轮转 k 位，将结果写回传入的 nums。
        //throw new UnsupportedOperationException("待独立实现：189. 轮转数组");
        int n = nums.length;

        int[] temp = new int[n];

        for (int i = 0; i < n; i++) {

            temp[(i + k) % n] = nums[i];

        }

        System.arraycopy(temp, 0, nums, 0, n);

    }


    public void rotateInPlace(int[] nums, int k) {

        int l = 0;
        int r = nums.length - 1;

        while (l < r) {
            int tmp = nums[r];
            nums[r] = nums[l];
            nums[l] = tmp;
            l++;
            r--;
        }

        k %= nums.length;
        int l1 = 0;
        int r1 = k - 1;
        while (l1 < r1) {
            int tmp = nums[r1];
            nums[r1] = nums[l1];
            nums[l1] = tmp;
            l1++;
            r1--;
        }


        int l2 = k;
        int r2 = nums.length - 1;
        while (l2 < r2) {
            int tmp = nums[r2];
            nums[r2] = nums[l2];
            nums[l2] = tmp;
            l2++;
            r2--;
        }


    }
}
