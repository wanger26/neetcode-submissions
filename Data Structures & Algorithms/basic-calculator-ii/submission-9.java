class Solution {
    public int calculate(String s) {
        char operation = '+';
        int num = 0;
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char character = s.charAt(i);
            if (Character.isDigit(character)) {
                num = num * 10 + (character - '0');
            } else if (character == '*' || character == '+' || character == '/' || character == '-') {
                if (operation == '*') {
                    stack.push(stack.pop() * num);
                } else if (operation == '/') {
                    stack.push(stack.pop() / num);
                } else if (operation == '-') {
                    stack.push(num * -1);
                } else {
                    stack.push(num);
                }

                num = 0;
                operation = character;
            }
        }
        stack.push(num);
        System.out.println(stack);
        int result = 0;
        while (!stack.isEmpty()) {
            if (operation == '*') {
                result += stack.pop() * stack.pop();
                operation = '+';
            } else if (operation == '/') {
                int divisor = stack.pop();
                result += stack.pop() / divisor;
                operation = '+';
            } else if (operation == '-') {
                int subtractor = stack.pop();
                result += stack.pop() - subtractor;
                operation = '+';
            } else {
                result += stack.pop();
            }
        }

        return result;
    }
}