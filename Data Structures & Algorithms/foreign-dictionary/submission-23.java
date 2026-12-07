class Solution {
    public String foreignDictionary(String[] words) {
        List<Integer>[] graph = new List[26];
        for (int i = 0; i < 26; i++) {
            graph[i] = new ArrayList<>();
        }


        Integer[] indegree = new Integer[26];
        for(String word : words) {
            for(int i = 0; i < word.length(); i++) {
                indegree[word.charAt(i) - 'a'] = 0;
            }
        }


        for (int i = 1; i < words.length; i++) {
            String word1 = words[i - 1];
            String word2 = words[i];

            int commonLength = Math.min(word1.length(), word2.length());
            int index = 0;
            while (index < commonLength && word1.charAt(index) == word2.charAt(index)) {
                index++;
            }

            if (index == commonLength) {
                if(word1.length() > word2.length()) {
                    return "";
                }
                continue;
            }

            int char1Index = word1.charAt(index) - 'a';
            int char2Index = word2.charAt(index) - 'a';
            graph[char1Index].add(char2Index);
            indegree[char2Index]++;
        }

        int totalNumberOfNodes = 0;
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < 26; i++) {
            if (indegree[i] != null) {
                totalNumberOfNodes++;
                if (indegree[i] == 0) {
                    queue.add(i);
                }
            }
        }

        StringBuilder result = new StringBuilder();
        while (!queue.isEmpty()) {
            int node = queue.poll();
            result.append((char) (node + 'a'));

            for(int neighbor : graph[node]) {
                indegree[neighbor]--;
                if(indegree[neighbor] == 0) {
                    queue.add(neighbor);
                }
            }
        }

        return result.length() == totalNumberOfNodes ? result.toString() : "";
    }
}
