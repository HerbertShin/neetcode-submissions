class Solution {
    public int findMin(int[] nums) {
        if (nums.length == 1) return nums[0];

        int min = 1000;

        int l = 0, r = nums.length - 1;

        while (l <= r) {
            if (nums[l] <= nums[r]) {
                return Math.min(min, nums[l]);
            }

            if (nums[l] > nums[r]) {
                int m = l + (r - l) / 2;

                if (nums[m] < nums[r]) {
                    r = m - 1;
                    min = Math.min(nums[m], min);
                } else {
                    l = m + 1;
                    min = Math.min(nums[r], min);
                }
            }
        }

        return min;
    }
}
