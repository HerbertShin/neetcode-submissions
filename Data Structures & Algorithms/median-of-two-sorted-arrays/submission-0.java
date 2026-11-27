class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if (nums1.length > nums2.length) return findMedianSortedArrays(nums2, nums1);

        int total = nums1.length + nums2.length;
        int half = (total + 1) / 2;

        int l = 0, r = nums1.length;

        while (l <= r) {
            int i = (l + r) / 2;
            int j = half - i;

            int aLeft = i == 0 ? Integer.MIN_VALUE : nums1[i - 1];
            int aRight = i == nums1.length ? Integer.MAX_VALUE : nums1[i];
            int bLeft = j == 0 ? Integer.MIN_VALUE : nums2[j - 1];
            int bRight = j == nums2.length ? Integer.MAX_VALUE : nums2[j];

            if (aLeft > bRight) {
                r = i - 1;
            } else if (bLeft > aRight) {
                l = i + 1;
            } else {
                int maxLeft = Math.max(aLeft, bLeft);
                int minRight = Math.min(aRight, bRight);

                if (total % 2 == 1) {
                    return maxLeft;
                }

                return ((double) maxLeft + minRight) / 2;
            }
        }

        return 0.0;
    }
}
