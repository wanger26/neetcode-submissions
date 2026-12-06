class Solution {

    private List<List<String>> result;

    public List<List<String>> partition(String s) {
        result = new ArrayList<>();
        backtrack(s, 0, 0, new ArrayList<>());
        return result;
    }

    private void backtrack(String s, int left, int right, List<String> current) {
        if(s.length() == right) {
            if(left == right) {
                result.add(new ArrayList<>(current));
            }

            return;
        }

        // Option 1: Current string is palindrom
        if(isPalindrome(s, left, right)) {
            current.add(s.substring(left, right+1));
            backtrack(s, right+1, right+1, current);
            current.removeLast();
        }

        // Option 2: Look for new partiton
        backtrack(s, left, right+1, current);
    }


    private boolean isPalindrome(String s, int left, int right) {
        while(left <= right) {
            if(s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }
}
