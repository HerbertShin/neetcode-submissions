class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        backtrack(nums, target, 0, 0, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] nums, int target, int sum, int start, List<Integer> subresult, List<List<Integer>> result) {
        if (sum == target) {
            result.add(new ArrayList<>(subresult));
            return;
        }

        for (int i = start; i < nums.length; i ++) {
            int nextSum = sum + nums[i];

            if (nextSum > target) break;

            subresult.add(nums[i]);

            backtrack(nums, target, nextSum, i, subresult, result);

            subresult.remove(subresult.size() - 1);
        }
    }

    /*
                2
               / \
              2   4
             / \ \
            2.  4 6
           /   /
          2   2
    */
}
