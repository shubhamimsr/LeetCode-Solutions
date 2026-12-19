class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        for(String word : words){
            sb.append(word);
            
            if(s.equals(sb.toString())){
                return s.equals(sb.toString()) ? true : false;
            }
        }
        return false;
    }
}