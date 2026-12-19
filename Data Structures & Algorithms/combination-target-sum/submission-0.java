class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        backtrack(nums, target, 0, new ArrayList<>(), 0, result);
        return result; 
    }

    private void backtrack(int[] nums, int target, int index, List<Integer> subresult, int sum, List<List<Integer>> result) {
        while (index < nums.length) {
            sum += nums[index];
            subresult.add(nums[index]);

            if (sum == target) {
                result.add(new ArrayList<>(subresult));
                sum -= nums[index ++];
                subresult.remove(subresult.size() - 1);
                return;
            }

            if (sum > target) {
                sum -= nums[index ++];
                subresult.remove(subresult.size() - 1);
                return;
            }
            
            backtrack(nums, target, index, subresult, sum, result);

            sum -= nums[index ++];
            subresult.remove(subresult.size() - 1);
        }
    }
}
