class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(candidates);
        backtrack(candidates, target, 0, 0, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] candidates, int target, int index, int sum, List<Integer> subresult, List<List<Integer>> result) {
        if (sum == target) {
            result.add(new ArrayList<>(subresult));
            return;
        }

        for (int i = index; i < candidates.length; i ++) {
            if (i > index && candidates[i] == candidates[i - 1]) continue;
            if (sum + candidates[i] > target) break;

            subresult.add(candidates[i]);
            backtrack(candidates, target, i + 1, sum + candidates[i], subresult, result);
            subresult.remove(subresult.size() - 1);
        }
    }
}
