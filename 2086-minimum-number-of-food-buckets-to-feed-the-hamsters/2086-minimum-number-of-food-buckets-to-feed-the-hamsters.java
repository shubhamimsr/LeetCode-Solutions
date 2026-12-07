class Solution {
    public int minimumBuckets(String hamsters) {
        int foodBuckets = 0;
        int i = 0;
        int n = hamsters.length();

        while(i < n){
            if(hamsters.charAt(i) == 'H'){
                //when 'H' has a '.' on RHS, it's obvious that the next-to-next hamster(if present), will be feeded. So increment to i+3
                if(i < (n-1) && hamsters.charAt(i+1) == '.'){       
                    foodBuckets++;
                    i += 3;
                }//when there are no '.' left on RHS of 'H', we keep a food-bucket at (i-1)th position, thus i++
                else if(i > 0 && hamsters.charAt(i-1) == '.'){
                    foodBuckets++;
                    i++;
                }
                //if there are hamsters sitting to adjacent places, them some-how either of the hamster will starv, so return -1    
                else{
                    return -1;      
                }
            }else
                 i++;
        }
        return foodBuckets;
    }
}