class Solution {
    public int kthGrammar(int n, int k) {
        int level= 1;
        int left = 1;
        int right = (int)Math.pow(2, n-1);

        int prev = 0;
        while(level < n) {
            int pivot = (left + right) / 2;
            if(k <= pivot) {
                right = pivot;
            } else {
                prev = prev == 0 ? 1 : 0;
                left = pivot + 1;
            }
            level++;
        }

        return prev;
    }
}
