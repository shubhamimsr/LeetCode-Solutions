class Solution {
    public int countPrefixes(String[] words, String s) {
        StringBuilder sb = new StringBuilder();

        String [] prefix = new String[s.length()];
        for(int i = 0; i < s.length(); i++){
            prefix[i] = sb.append(s.charAt(i)).toString();
        }

        int count = 0;
        for(String word : words){
            for(int i = 0; i < s.length(); i++){
                if(prefix[i].equals(word)){
                    count++;
                }
            }
            // if()
        }
        System.out.println(Arrays.toString(prefix));
        return count;
    }
}