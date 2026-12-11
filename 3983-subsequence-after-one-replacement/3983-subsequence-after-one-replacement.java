class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length();
        int n = t.length();

        int leftFreeFromIdx [] = new int[m];
        Arrays.fill(leftFreeFromIdx, 100001);
        // System.out.println(Arrays.toString(leftFreeFromIdx));
        int j = 0;
        for(int i=0; i<m; i++){
            while((j<n) && s.charAt(i) != t.charAt(j)){
                j++;
            }
            
            if(j == n)
                break;
            
            leftFreeFromIdx[i] = j+1;
            j++;
        }

        int rightFreeFromIdx [] = new int[m];
        Arrays.fill(rightFreeFromIdx, -1);
        // System.out.println(Arrays.toString(rightFreeFromIdx));
        j = n-1;
        for(int i=m-1; i>=0; i--){
            while((j>=0) && s.charAt(i) != t.charAt(j)){
                j--;
            }

            if(j < 0)
                break;
            
            rightFreeFromIdx[i] = j-1;
            j--;
        }


        for(int i=0; i<m; i++){
            int freeFromLeft  = ( i  > 0) ? leftFreeFromIdx[i-1]  : 0;
            int freeFromRight = (i+1 < m) ? rightFreeFromIdx[i+1] : n-1;

            if(freeFromLeft <= freeFromRight)
                return true;
        }
        return false;
    }
}