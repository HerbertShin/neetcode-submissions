class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(candidates);
        backtrack(candidates, target, 0, 0, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] candidates, int target, int index, int sum, List<Integer> subresult, List<List<Integer>> result) {
        boolean[] visited = new boolean[50];

        while (index < candidates.length) {
            if (visited[candidates[index] - 1]) {
                index ++;
                continue;
            }

            visited[candidates[index] - 1] = true;
            sum += candidates[index];
            subresult.add(candidates[index]);

            if (sum == target) {
                result.add(new ArrayList<>(subresult));
                subresult.remove(subresult.size() - 1);
                return;
            }

            if (sum > target) {
                subresult.remove(subresult.size() - 1);
                return;
            }

            backtrack(candidates, target, index + 1, sum, subresult, result);

            sum -= candidates[index ++];
            subresult.remove(subresult.size() - 1);
        }
    }
}
