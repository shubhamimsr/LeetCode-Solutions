class Solution {
    private boolean solve(int i, int j, String s1, String s2){
        if(j == s2.length())
            return true;
        if(i == s1.length())
            return false;
        
        char currChar = s1.charAt(i);
        char nextChar = (char) ('a' + (currChar-'a'+1) % 26);
        if(currChar == s2.charAt(j) || nextChar == s2.charAt(j))
            return solve(i+1, j+1, s1, s2);

        return solve(i+1, j, s1, s2);
    }
    public boolean canMakeSubsequence(String s1, String s2) {
        if(s2.length() > s1.length())
            return false;

        return solve(0,0, s1, s2);
    }
}