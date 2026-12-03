class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>();
        for(int i=0;i<numCourses;i++) {
            graph.add(new ArrayList<>());
        }

        int[] indeg = new int[numCourses];
        for(int[] preq: prerequisites) {
            int a = preq[0];
            int b = preq[1];

            graph.get(b).add(a);
            indeg[a]++;
        }

        Queue<Integer> q = new LinkedList<>();
        for(int i=0;i<numCourses;i++) {
            if(indeg[i]==0) q.add(i);
        }

        int idx = 0;
        int[] order = new int[numCourses];

        while(!q.isEmpty()) {
            int course = q.poll();
            order[idx++] = course;

            for(int next: graph.get(course)) {
                indeg[next]--;
                if(indeg[next] == 0) {
                    q.add(next);
                }
            }
        }
        if(idx == numCourses)  return order;
        return new int[0];
    }
}