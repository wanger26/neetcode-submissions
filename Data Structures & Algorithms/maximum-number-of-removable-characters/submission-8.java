class Solution {
    public int maximumRemovals(String s, String p, int[] removable) {
        int left = 0;
        int right = removable.length - 1;

        int result = 0;
        while (left <= right) {
            int pivot = (left + right) / 2;

            int[] toRemove = new int[pivot+1];
            for(int i = 0; i <= pivot; i++) {
                toRemove[i] = removable[i];
            }
            Arrays.sort(toRemove);
            
            boolean isValid = true;
            int sIndex = 0;
            int pIndex = 0;
            int rIndex = 0;
            while(sIndex < s.length() && pIndex < p.length()) {
                if(rIndex < toRemove.length && sIndex == toRemove[rIndex]) {
                    rIndex++;
                    sIndex++;
                    continue;
                } else if(s.charAt(sIndex) != p.charAt(pIndex)) {
                    sIndex++;
                    continue;
                }
                sIndex++;
                pIndex++;
            }

            if(pIndex == p.length()) {
                result = pivot + 1;
                left = pivot + 1;
            } else {
                right = pivot - 1;
            }
        }

        return result;
    }
}
