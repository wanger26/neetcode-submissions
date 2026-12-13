class Solution {
    public int kthGrammar(int n, int k) {

        int currentNode = 0;
        int left = 1;
        int right = (int)Math.pow(2, n-1);

        while(left < right) {
            int middle = (left + right)/2;

            if(k <= middle) {
                right = middle;
            } else {
                currentNode = currentNode == 0 ? 1 : 0;
                left = middle + 1;
            }
        }

        return currentNode;
    }
}
