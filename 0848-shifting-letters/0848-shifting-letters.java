class Solution {
    public String shiftingLetters(String s, int[] shifts) {
        int n = s.length();

        int postfixSum[] = new int[n];
        int sum=0;
        for(int i=n-1; i>=0; i--){      //postfix Sum of shifts array
            sum = (sum + shifts[i])%26; //modulo 26 here prevents integer overflow
            postfixSum[i] = sum;
        }
        // System.out.println(Arrays.toString(postfixSum));
        
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<n; i++){
            char curr = (char) ('a' + (s.charAt(i)-'a' + postfixSum[i]) % 26);
            sb.append(curr);            
        }
        return sb.toString();
    }
}