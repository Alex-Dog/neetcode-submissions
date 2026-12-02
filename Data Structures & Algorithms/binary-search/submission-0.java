class Solution {
    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        while (left <= right) {
            int index = left + (right - left) / 2;
            int current = nums[index];
            if (current > target) {
                right = index - 1;
            } else if (current < target) {
                left = index + 1;
            } else {
                return index;
            }
        }
        return -1;
    }
}