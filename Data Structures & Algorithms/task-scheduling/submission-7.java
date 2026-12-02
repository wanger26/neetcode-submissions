class Solution {
    public int leastInterval(char[] tasks, int n) {
        // x,x,y,y,z,z
        // 4. x_,x
        // x,_,x,_
        int[] frequency = new int[26];
        int maxFrequency = -1;
        int maxFrequencyIndex = -1;
        for(char task : tasks) {

            int index = task - 'A';
            frequency[index]++;

            if(frequency[index] > maxFrequency) {
                maxFrequency = frequency[index];
                 maxFrequencyIndex = index;
            }
        }

        frequency[maxFrequencyIndex] = 0;
        int emptySlots = (maxFrequency - 1) * n;
        for(int i = 0; i < 26; i++) {
            emptySlots -= Math.min(maxFrequency - 1, frequency[i]);
        }

        return Math.max(0, emptySlots) + tasks.length;
    }
}
