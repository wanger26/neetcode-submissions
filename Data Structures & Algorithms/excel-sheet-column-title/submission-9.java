class Solution {

    // 52 / 26

    private static final int COLUMNS = 26;

    public String convertToTitle(int columnNumber) {
        StringBuilder result = new StringBuilder();
        backtrack(columnNumber, result);

        return result.toString();
    }

    private void backtrack(int columnNumber, StringBuilder bldr) {
        if(columnNumber <= 26) {
            bldr.append((char) (columnNumber - 1 + 'A'));
            return;
        }

        backtrack((columnNumber - 1) / 26, bldr);
        bldr.append((char) ((columnNumber - 1) % 26 + 'A'));
    }
}