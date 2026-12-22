class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int left = 0, right = 0;
        ArrayDeque<Integer> window = new ArrayDeque<>();
        int[] res = new int[nums.length - k + 1];

        while (right < nums.length) {
            while (!window.isEmpty() && 
            nums[window.peekLast()] < nums[right]) {
                window.pollLast();
            }
            window.addLast(right);

            if (left > window.peekFirst()) {
                window.pollFirst();
            }

            if (right - left + 1 == k) {
                res[left] = nums[window.peekFirst()];
                left++;
            }

            right++;
        }

        return res;
        
    }
}
