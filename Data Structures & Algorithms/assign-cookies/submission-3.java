class Solution {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);

        int n = g.length;
        int m = s.length;

        int sIndex = m - 1;
        int result = 0;
        for(int i = n-1; i >= 0 && sIndex >= 0; i--) {
            if(g[i] <= s[sIndex]) {
                result++;
                sIndex--;
            }
        }

        return result;
    }
}