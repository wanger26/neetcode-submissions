class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {

        // Time: O(n^2*m) where m is the word length
        // Space: O(n^2)
        Map<String, List<String>> graph = new HashMap<>();
        wordList.add(beginWord);
        for(String word : wordList) {
            graph.put(word, new ArrayList<>());
        }

        for(int i = 0; i < wordList.size(); i++) {
            for(int j = 0; j < wordList.size(); j++) {
                if(i == j) {
                    continue;
                }

                String word1 = wordList.get(i);
                String word2 = wordList.get(j);

                int differences = 0;
                for(int k = 0; k < word1.length(); k++) {
                    if(word1.charAt(k) != word2.charAt(k)) {
                        differences++;
                    }
                }

                if(differences == 1) {
                    graph.get(word1).add(word2);
                    graph.get(word2).add(word1);
                }
            }
        }

        if(!graph.containsKey(endWord) || graph.get(endWord).isEmpty()) {
            return 0;
        }

        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();
        visited.add(beginWord);
        queue.add(beginWord);

        int result = 0;
        while(!queue.isEmpty()) {
            result++;

            int initalSize = queue.size();
            for(int i = 0; i < initalSize; i++) {
                String node = queue.poll();
                if(node.equals(endWord)) {
                    return result;
                }

                for(String neighbor : graph.get(node)) {
                    if(!visited.add(neighbor)) {
                        continue;
                    }

                    queue.add(neighbor);
                }
            }
        }

        return visited.contains(endWord) ? result : 0;
    }
}
