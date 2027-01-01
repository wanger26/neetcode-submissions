class Solution {
    public int numSquares(int n) {

        if(n == 1) {
            return 1;
        }

        List<Integer> perfectSquares = new ArrayList<>();
        int base = 1;
        while(base * base <= n) {
            perfectSquares.add(base * base);
            base++;
        }

        Queue<Integer> queue = new LinkedList<>();
        queue.add(n);

        Set<Integer> visited = new HashSet<>();

        int result = 1;
        while(!queue.isEmpty()) {
            int initalSize = queue.size();
            for(int i = 0; i < initalSize; i++) {
                int num = queue.poll();

                for(int square : perfectSquares) {
                    if(square == num) {
                        return result;
                    } else if (square > num) {
                        break;
                    } else if (visited.add(num - square)) {
                        queue.add(num - square);
                    }
                }
            }
            result++;
        }

        return result;

    }
}