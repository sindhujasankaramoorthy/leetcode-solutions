class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>();

        for(int i=0 ;i<numCourses; i++) {
            graph.add(new ArrayList<>());
        }

        int[] indeg = new int[numCourses];
        for(int[] prereq : prerequisites) {
            int a = prereq[0];
            int b = prereq[1];

            graph.get(b).add(a);
            indeg[a]++;
        }

        Queue<Integer> q = new LinkedList<>();
        
        for(int i=0;i<numCourses; i++) {
            if(indeg[i]==0) q.add(i);
        }

        int c = 0;
        while(!q.isEmpty()) {
            c++;
            int course = q.poll();
            for(int next : graph.get(course)) {
                indeg[next]--;
                if(indeg[next]==0) {
                    q.add(next);
                }
            }
        }
        return c == numCourses;
    }
}