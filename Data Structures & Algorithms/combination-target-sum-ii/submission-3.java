class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(candidates);
        backtrack(candidates, target, new ArrayList<>(), result, 0, 0);
        return result;
    }

    private void backtrack(int[] candidates, int target, List<Integer> subresult, List<List<Integer>> result, int start, int sum) {
        if (sum == target) {
            result.add(new ArrayList<>(subresult));
            return;
        }

        for (int i = start; i < candidates.length; i ++) {
            if (i > start && candidates[i] == candidates[i - 1]) {
                continue;
            }

            if (sum + candidates[i] > target) {
                break;
            }

            subresult.add(candidates[i]);
            backtrack(candidates, target, subresult, result, i + 1, sum + candidates[i]);
            subresult.remove(subresult.size() - 1);
        }
    }
}
