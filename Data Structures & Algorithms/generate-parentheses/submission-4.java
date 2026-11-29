class Solution {
    public List<String> generateParenthesis(int n) {

        // Time: O(n!)
        // Space: O(n)
        List<String> result = new ArrayList<>();
        generateParenthesis(n, n, new StringBuilder(), result);
        return result;
    }

    private void generateParenthesis(int openingBrackets, int closingBrackets, StringBuilder current, List<String> result) {
        if(openingBrackets == 0 && closingBrackets == 0) {
            result.add(current.toString());
        }

        // Option 1: Create opening bracket
        if(openingBrackets > 0) {
            current.append('(');
            generateParenthesis(openingBrackets - 1, closingBrackets, current, result);
            current.deleteCharAt(current.length()-1);
        }

        // Option 2: Create closing bracket
        if(openingBrackets < closingBrackets) {
            current.append(')');
            generateParenthesis(openingBrackets, closingBrackets - 1, current, result);
            current.deleteCharAt(current.length()-1);
        }
    }
}
