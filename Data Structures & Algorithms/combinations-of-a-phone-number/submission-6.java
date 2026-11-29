class Solution {
    public List<String> letterCombinations(String digits) {

        // Time: O(n*4^n)
        // Space: O(n)

        if(digits.isEmpty()) {
            return new ArrayList<>();
        }

        Map<Character, List<Character>> numToChars = new HashMap<>();
        numToChars.put('2', List.of('a', 'b', 'c'));
        numToChars.put('3', List.of('d', 'e', 'f'));
        numToChars.put('4', List.of('g', 'h', 'i'));
        numToChars.put('5', List.of('j', 'k', 'l'));
        numToChars.put('6', List.of('m', 'n', 'o'));
        numToChars.put('7', List.of('p', 'q', 'r', 's'));
        numToChars.put('8', List.of('t', 'u', 'v'));
        numToChars.put('9', List.of('w', 'x', 'y', 'z'));

        List<String> result = new ArrayList<>();
        backtracking(numToChars, digits, 0, new StringBuilder(), result);

        return result;
    }

    private void backtracking(Map<Character, List<Character>> numToChars, String digits, int index, StringBuilder current, List<String> result) {
        if(index == digits.length()) {
            result.add(current.toString());
            return;
        }

        for(char character : numToChars.get(digits.charAt(index))) {
            current.append(character);
            backtracking(numToChars, digits, index + 1, current, result);
            current.deleteCharAt(current.length() - 1);
        }
    }
}
