class Solution {
    public boolean makesquare(int[] matchsticks) {
        int totalLength = 0;
        int maxLength = 0;
        for (int matchstick : matchsticks) {
            totalLength += matchstick;
            maxLength = Math.max(maxLength, matchstick);
        }

        if (totalLength % 4 != 0 || maxLength > totalLength / 4) {
            return false;
        }

        Arrays.sort(matchsticks);

        int target = totalLength / 4;
        return backtrack(matchsticks, 0, target, new int[4]);
    }

    private boolean backtrack(int[] matchsticks, int index, int target, int[] sides) {
        if (index == matchsticks.length) {
            for (int side : sides) {
                if (side != target) {
                    return false;
                }
            }
            return true;
        }

        for (int i = 0; i < sides.length; i++) {
            if (sides[i] + matchsticks[index] <= target) {
                sides[i] += matchsticks[index];
                if (backtrack(matchsticks, index + 1, target, sides)) {
                    return true;
                } else if (sides[i] == 0) {
                    break;
                }
                sides[i] -= matchsticks[index];
            }
        }

        return false;
    }
}