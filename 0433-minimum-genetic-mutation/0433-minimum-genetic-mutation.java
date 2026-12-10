class Solution {
    public int minMutation(String startGene, String endGene, String[] bank) {
        Set<String> set = new HashSet<>();
        for(int i = 0 ; i < bank.length; i++) {
            set.add(bank[i]);
        }

        Queue<String> q = new LinkedList<>();
        q.offer(startGene);
        int co = 0;

        while(!q.isEmpty()) {
            int size = q.size();
            co++;

            for(int i = 0; i < size; i++) {
                String curr = q.poll();
                set.remove(curr);
                if(curr.equals(endGene)) {
                    return co-1;
                }
                
                for(String x : set) {
                    int c = 0;
                    for(int j = 0;j <curr.length(); j++) {
                        if(curr.charAt(j) != x.charAt(j)) {
                            c++;
                        }
                    }
                    if(c==1) {
                        q.offer(x);
                    }
                }
            }
        }
        return -1;
    }
}