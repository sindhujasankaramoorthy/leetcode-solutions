class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, List<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> degree = new HashMap<>();

        for(int i = 0;i<pairs.length; i++) {
            int u = pairs[i][0];
            int v = pairs[i][1];

            graph.putIfAbsent(u, new ArrayList<>());
            graph.get(u).add(v);

            degree.put(u, degree.getOrDefault(u,0)+1); // for incoming we'll do -1 and outgoing its +1 
            degree.put(v, degree.getOrDefault(v,0)-1);
        }       

        int start = pairs[0][0];
        for(int node : degree.keySet()) {
            if(degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        Deque<Integer> st = new ArrayDeque<>();
        List<Integer> path = new ArrayList<>();
        st.push(start);

        while(!st.isEmpty()) {
            int node = st.peek();

            if(graph.containsKey(node) &&
               !graph.get(node).isEmpty()) {

                int next = graph.get(node).remove(
                    graph.get(node).size() - 1
                );
                st.push(next);
            } else {
                path.add(st.pop());
            }
        }
        Collections.reverse(path);

        int[][] ans = new int[pairs.length][2];
        for(int i = 0; i < pairs.length; i++) {
            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }

        return ans;
    }
}