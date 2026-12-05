class Solution {
    public String foreignDictionary(String[] words) {
        Set<Integer>[] graph = new Set[26];
        for (int i = 0; i < 26; i++) {
            graph[i] = new HashSet<>();
        }

        int[] indegree = new int[26];
        Arrays.fill(indegree, -1);
        for (String word : words) {
            for (int i = 0; i < word.length(); i++) {
                indegree[word.charAt(i) - 'a'] = 0;
            }
        }

        for (int i = 1; i < words.length; i++) {
            String first = words[i - 1];
            String second = words[i];
            int limit = Math.min(first.length(), second.length());
            int j = 0;

            while (j < limit && first.charAt(j) == second.charAt(j)) {
                j++;
            }

            if (j == limit) {
                if (first.length() > second.length()) {
                    return "";
                }
                continue;
            }

            int from = first.charAt(j) - 'a';
            int to = second.charAt(j) - 'a';

            if (graph[from].add(to)) {
                indegree[to]++;
            }
        }

        int totalNodes = 0;
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < 26; i++) {
            if (indegree[i] == 0) {
                queue.add(i);
            }

            if (indegree[i] != -1) {
                totalNodes++;
            }
        }

        int visited = 0;
        StringBuilder result = new StringBuilder();
        while (!queue.isEmpty()) {
            int node = queue.poll();
            result.append((char) (node + 'a'));
            for (int neighbor : graph[node]) {
                indegree[neighbor]--;
                if (indegree[neighbor] == 0) {
                    queue.add(neighbor);
                }
            }
        }

        return result.length() == totalNodes ? result.toString() : "";
    }
}
