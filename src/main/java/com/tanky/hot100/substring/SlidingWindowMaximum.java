package com.tanky.hot100.substring;

import java.util.PriorityQueue;

public class SlidingWindowMaximum {

    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        PriorityQueue<int[]> pq = new PriorityQueue<>(
                (pair1, pair2) -> pair1[0] != pair2[0] ? pair2[0] - pair1[0] : pair2[1] - pair1[1]);
        for (int i = 0; i < k; ++i) {
            pq.offer(new int[] {nums[i], i});
        }
        int[] ans = new int[n - k + 1];
        ans[0] = pq.peek()[0];
        for (int i = k; i < n; ++i) {
            pq.offer(new int[] {nums[i], i});
            while (pq.peek()[1] <= i - k) {
                pq.poll();
            }
            ans[i - k + 1] = pq.peek()[0];
        }
        return ans;
    }

    public int[] maxSlidingWindowV1(int[] nums, int k) {

        int n = nums.length;

        int[] res = new int[n - k + 1];

        for (int i = 0; i <= n - k; i++) {
            int ans = Integer.MIN_VALUE;
            for (int j = i; j <= i + k - 1; j++) {
                ans = Math.max(nums[j], ans);
            }
            res[i] = ans;
        }

        return res;
    }
}
