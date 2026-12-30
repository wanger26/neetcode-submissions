class Solution {

    private List<List<Integer>> result;

    public List<List<Integer>> combine(int n, int k) {
        result = new ArrayList<>();
        backtrack(1, n, k, new ArrayList<>());
        return result;
    }

    private void backtrack(int number, int n, int k, List<Integer> current) {
        if(current.size() == k) {
            result.add(new ArrayList<>(current));
            return;
        }

        // Option 1: Include current number
        current.add(number);
        backtrack(number + 1, n, k, current);
        current.removeLast();

        // Option 2: Skip
        if (n - number >= k - current.size()) {
            backtrack(number + 1, n, k, current);
        }   
    }
}