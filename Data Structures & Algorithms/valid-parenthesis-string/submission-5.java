class Solution {
    public boolean checkValidString(String s) {
        Stack<Integer> openingBrackets = new Stack<>();
        Stack<Integer> stars = new Stack<>();

        for(int i = 0; i < s.length(); i++) {
            char character = s.charAt(i);

            if(character == '(') {
                openingBrackets.push(i);
            } else if (character == '*') {
                stars.push(i);
            } else {
                if(!openingBrackets.isEmpty()) {
                    openingBrackets.pop();
                } else if (!stars.isEmpty()) {
                    stars.pop();
                } else {
                    return false;
                }
            }
        }

        while(!openingBrackets.isEmpty() && !stars.isEmpty()) {
            if(stars.peek() < openingBrackets.peek()) {
                return false;
            }
            stars.pop();
            openingBrackets.pop();
        }

        return openingBrackets.isEmpty();
    }
}
