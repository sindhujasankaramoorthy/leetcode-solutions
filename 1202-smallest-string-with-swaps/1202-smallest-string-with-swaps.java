class Solution {
    int[] parent;
    public int find(int x) {
        if(parent[x] != x) parent[x]=find(parent[x]);
        return parent[x];
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        parent = new int[s.length()];
        for(int i=0; i<parent.length; i++) {
            parent[i]=i;
        }

        for(List<Integer> pair : pairs) {
            int a= find(pair.get(0));
            int b= find(pair.get(1));

            if(a!=b) parent[a] = b;
        }

        Map<Integer, PriorityQueue<Character>> map = new HashMap<>();

        for(int i=0;i<parent.length;i++) {
            int root = find(i);
            map.putIfAbsent(root, new PriorityQueue<>());
            map.get(root).add(s.charAt(i));
        }

        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length(); i++) {
            sb.append(map.get(find(i)).poll());
        }
        return sb.toString();
    }
}