class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        int[] pFreq = new int[26];
        for (int i = 0; i < p.length(); i++) {
            pFreq[p.charAt(i) - 'a']++;
        }

        List<Integer> result = new ArrayList<>();

        int[] sFreq = new int[26];
        int left = 0;
        for (int right = 0; right < s.length(); right++) {
            int charIndex = s.charAt(right) - 'a';
            sFreq[charIndex]++;

            while (pFreq[charIndex] < sFreq[charIndex]) {
                sFreq[s.charAt(left) - 'a']--;
                left++;
            }

            boolean found = true;
            for (int i = 0; i < 26 && found; i++) {
                if (pFreq[i] != sFreq[i]) {
                    found = false;
                }
            }

            if (found) {
                result.add(left);
                sFreq[s.charAt(left) - 'a']--;
                left++;
            }
        }

        return result;
    }
}
