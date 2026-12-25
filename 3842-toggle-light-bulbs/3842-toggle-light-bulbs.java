class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> set = new TreeSet<>();
        for(Integer n : bulbs){
            if(set.contains(n)){
                set.remove(n);
            }else{
                set.add(n);
            }
        }

        return set.stream()
                    .toList();
    }
}