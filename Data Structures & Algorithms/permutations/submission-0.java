class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, new boolean[20], new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] nums, boolean[] visited, List<Integer> subresult, List<List<Integer>> result) {
        if (subresult.size() == nums.length) {
            result.add(new ArrayList<>(subresult));
        }

        for (int i = 0; i < nums.length; i ++) {
            if (visited[10 + nums[i]]) continue;

            visited[10 + nums[i]] = true;
            subresult.add(nums[i]);
            backtrack(nums, visited, subresult, result);
            subresult.remove(subresult.size() - 1);
            visited[10 + nums[i]] = false;
        }
    }
}
