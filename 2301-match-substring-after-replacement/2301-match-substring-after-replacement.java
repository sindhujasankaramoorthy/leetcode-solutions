class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        Set<String> set = new HashSet<>();
        boolean f = false;

        for(char[] x: mappings) {
            set.add(""+ x[0] + x[1]);
        }

        for(int i = 0; i <= s.length() - sub.length() ; i++) {
            f = true;

            for(int j =0; j< sub.length(); j++) {
                if(s.charAt(i+j) != sub.charAt(j)) {
                    String dumm = ""+ sub.charAt(j) + s.charAt(i+j);

                    if(!set.contains(dumm)) {
                        f = false;
                        break;
                    }
                }
            }
            if(f) return true;
        }
        return false;
    }
}