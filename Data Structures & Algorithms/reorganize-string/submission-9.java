class Solution {
    public String reorganizeString(String s) {
        int n = s.length();

        int[] freq = new int[26];
        for(int i = 0; i < n; i++) {
            freq[s.charAt(i) - 'a']++;
        }

        PriorityQueue<Integer> maxQueue = new PriorityQueue<>((a,b) -> freq[b] - freq[a]);
        for(int i = 0; i < 26; i++) {
            if(freq[i] > 0) {
                maxQueue.add(i);
            }
        }

        if(freq[maxQueue.peek()] > (n + 1)/2) {
            return "";
        }

        int onHold = -1;

        StringBuilder result = new StringBuilder();
        while(!maxQueue.isEmpty()) {

            int index = maxQueue.poll();
            char character = (char) (index +'a');
            result.append(character);
            freq[index]--;

            if(onHold != -1) {
                maxQueue.add(onHold);
            }
            
            if (freq[index] == 0) {
                onHold = -1;
            } else {
                onHold = index;
            }
        }

        return result.toString();
    }
}