class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        Queue<Integer> q = new LinkedList<>();
        boolean[] vis = new boolean[rooms.size()];

        q.offer(0);
        vis[0] = true;

        while(!q.isEmpty()) {
            int size = q.size();

            for(int i = 0; i< size; i++) {
                int key = q.poll();
                
                for(int room : rooms.get(key)) {
                    if(!vis[room]) {
                        vis[room] = true;
                        q.offer(room);
                    }
                }
            }
        }
        for(int i = 0; i < vis.length; i++) {
            if(!vis[i]) return false;
        }
        return true;
    }
}