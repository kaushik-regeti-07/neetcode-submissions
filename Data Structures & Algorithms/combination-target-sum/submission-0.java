class Solution {
    private List<List<Integer>> result;

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        result = new ArrayList<>();
        choose(candidates, 0, target, new ArrayList<>());
        return result;
    }

    private void choose(int[] candidates, int i, int remaining, List<Integer> bag) {
        if (remaining == 0) {                        // exact sum reached
            result.add(new ArrayList<>(bag));
            return;
        }
        if (i == candidates.length || remaining < 0) {   // no numbers left, or went over
            return;
        }

        bag.add(candidates[i]);                      // take it, stay at i
        choose(candidates, i, remaining - candidates[i], bag);

        bag.remove(bag.size() - 1);                  // undo
        choose(candidates, i + 1, remaining, bag);   // skip it for good
    }
}