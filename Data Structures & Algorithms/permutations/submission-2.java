class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, new ArrayList<>(), result, new boolean[nums.length]);
        return result;
    }

    private void backtrack(int[] nums, List<Integer> subresult, List<List<Integer>> result, boolean[] visited) {
        if (subresult.size() == nums.length) {
            result.add(new ArrayList<>(subresult));
            return;
        }

        for (int i = 0; i < nums.length; i ++) {
            if (visited[i]) {
                continue;
            }

            visited[i] = true;
            subresult.add(nums[i]);
            backtrack(nums, subresult, result, visited);
            visited[i] = false;
            subresult.remove(subresult.size() - 1);
        }
    }
}
