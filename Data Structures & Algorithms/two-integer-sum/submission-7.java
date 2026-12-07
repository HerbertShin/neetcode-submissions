class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seenMapping = new HashMap<>();
        int[] result = new int[2];

        for (int i = 0; i < nums.length; i ++) {
            int jVal = target - nums[i];

            if (seenMapping.containsKey(jVal)) {
                result[0] = seenMapping.get(jVal);
                result[1] = i;
                break;
            }

            seenMapping.put(nums[i], i);
        }

        return result;
    }
}
