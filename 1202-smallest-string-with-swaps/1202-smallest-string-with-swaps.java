class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (List<Integer> pair : pairs) {
            int u = pair.get(0);
            int v = pair.get(1);

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        boolean[] visited = new boolean[n];
        char[] result = s.toCharArray();

        for (int i = 0; i < n; i++) {

            if (visited[i]) continue;

            Queue<Integer> q = new LinkedList<>();

            List<Integer> indices = new ArrayList<>();

            List<Character> characters = new ArrayList<>();

            q.add(i);
            visited[i] = true;

            while (!q.isEmpty()) {

                int node = q.poll();

                indices.add(node);
                characters.add(s.charAt(node));

                for (int neighbor : adj.get(node)) {

                    if (!visited[neighbor]) {
                        visited[neighbor] = true;
                        q.offer(neighbor);
                    }
                }
            }

            Collections.sort(indices);
            Collections.sort(characters);
            for (int j = 0; j < indices.size(); j++) {
                result[indices.get(j)] = characters.get(j);
            }
        }

        return new String(result);
        
    }
}