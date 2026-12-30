class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        int n = asteroids.length;

        // [0] -> Index
        // [1] -> Size
        Stack<Integer> rightAsteroids = new Stack<>();
        Stack<Integer> surivingLeft = new Stack<>();
        for (int i = 0; i < n; i++) {
            boolean right = asteroids[i] > 0;
            int size = Math.abs(asteroids[i]);

            if (right) {
                rightAsteroids.add(i);
            } else {
                if (rightAsteroids.isEmpty()) {
                    surivingLeft.push(i);
                } else {
                    while (!rightAsteroids.isEmpty() && asteroids[rightAsteroids.peek()] < size) {
                        rightAsteroids.pop();
                    }

                    if (rightAsteroids.isEmpty()) {
                        surivingLeft.push(i);
                    } else if (asteroids[rightAsteroids.peek()] == size) {
                        rightAsteroids.pop();
                    }
                }
            }
        }

        int[] result = new int[rightAsteroids.size() + surivingLeft.size()];
        int index = result.length - 1;
        while (!rightAsteroids.isEmpty() || !surivingLeft.isEmpty()) {
            if (!rightAsteroids.isEmpty() && !surivingLeft.isEmpty()) {
                if (rightAsteroids.peek() > surivingLeft.peek()) {
                    result[index--] = asteroids[rightAsteroids.pop()];
                } else {
                    result[index--] = asteroids[surivingLeft.pop()];
                }
            } else if (!rightAsteroids.isEmpty()) {
                result[index--] = asteroids[rightAsteroids.pop()];
            } else {
                result[index--] = asteroids[surivingLeft.pop()];
            }
        }

        return result;
    }
}