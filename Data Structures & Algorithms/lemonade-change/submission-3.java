class Solution {
    public boolean lemonadeChange(int[] bills) {
        if (bills[0] != 5) {
            return false;
        }

        int[] change = new int[3];
        for (int bill : bills) {
            if (bill == 5) {
                change[0]++;
            } else if (bill == 10) {
                if (change[0] >= 1) {
                    change[0]--;
                    change[1]++;
                } else {
                    return false;
                }
            } else {
                if (change[0] >= 1 && change[1] >= 1) {
                    change[0]--;
                    change[1]--;
                    change[2]++;
                } else if (change[0] >= 3) {
                    change[0] -= 3;
                    change[2]++;
                } else {
                    return false;
                }
            }
        }

        return true;
    }
}