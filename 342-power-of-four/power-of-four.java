class Solution {
    public boolean isPowerOfFour(int n) {
        boolean isPowerOfTwo = n>0 && (n&(n-1))==0;
        // boolean checkOddSet = (n & 0b1010101010101)!=0;
        // return isPowerOfTwo && checkOddSet;
        return isPowerOfTwo && n%3==1;
    }
}