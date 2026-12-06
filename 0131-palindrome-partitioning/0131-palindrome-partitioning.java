class Solution {
    List<List<String>> res = new ArrayList<>();

    public List<List<String>> partition(String s) {
        dfs(s,0, new ArrayList<>());
        return res;
    }

    public void dfs(String s, int idx, List<String> l) {
        if(idx == s.length()) {
            res.add(new ArrayList<>(l));
            return;
        }

        for(int end = idx; end < s.length(); end++) {
            String temp = s.substring(idx, end+1);

            if(isPalin(temp)) {
                l.add(temp);
                dfs(s, end+1, l);
                l.remove(l.size()-1);
            }
        }
    }

    public boolean isPalin(String s) {
        int l =0, r=s.length()-1;
        while(l<r) {
            if(s.charAt(l) != s.charAt(r)) {
                return false;
            }
            l++;
            r--;
        }
        return true;
    }
}