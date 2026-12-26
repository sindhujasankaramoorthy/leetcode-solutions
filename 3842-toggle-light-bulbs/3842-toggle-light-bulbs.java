class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> l = new ArrayList<>();

        for(int x: bulbs) {
            if(!l.contains(x)) {
                l.add(x);
            }else{
                l.remove(Integer.valueOf(x));
            }
        }
        Collections.sort(l);
        return l;
    }
}