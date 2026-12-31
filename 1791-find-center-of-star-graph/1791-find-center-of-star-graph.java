class Solution {
    public int findCenter(int[][] edges) {
        // Map<Integer, Integer> map = new HashMap<>();
        // Set<Integer> set = new HashSet<>();
        
        // for(int i = 0; i < edges.length; i++) {
        //     map.put(edges[i][0], map.getOrDefault(edges[i][0], 0) + 1);
        //     map.put(edges[i][1], map.getOrDefault(edges[i][1], 0) + 1);
        //     set.add(edges[i][0]);
        //     set.add(edges[i][1]);
        // }

        // for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
        //     if(entry.getValue() == set.size()-1) {
        //         return entry.getKey();
        //     }
        // }

        // return 0;

        if(edges[0][0] == edges[1][0] || edges[0][0] == edges[1][1]) {
            return edges[0][0];
        }
        return edges[0][1];
    }
}                                                                                                      