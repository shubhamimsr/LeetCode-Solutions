class Solution {

    private char shift(char ch, int i) {
        return (char) ((ch - '0' + i));
    }

    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder(s);

        for (int i=1; i<sb.length(); i=(i+2)) {

            if ((i >= 1) && Character.isDigit(sb.charAt(i))) {
                char setChar = shift(sb.charAt(i-1), (int)sb.charAt(i));
                sb.setCharAt(i, setChar);
            }
        }
        return sb.toString();
    }
}