class Solution {
    public int longestPalindrome(String[] words) {
        int frq[] = new int[26*26];
        for(String word : words){
            int a = word.charAt(0)-'a';
            int b = word.charAt(1)-'a';
            frq[a+b*26]++;
        }
        int result = 0;
        boolean middle = false;
        for(int i=0;i<26;i++){
            for(int j=i;j<26;j++){
                int idx1 = i+j*26;
                int idx2 = j+i*26;
                if(i==j){
                   result+=(frq[idx1]/2)*4;
                   if(frq[idx1]%2==1){
                    middle = true;
                   }
                }
                else{
                    result += Math.min(frq[idx1],frq[idx2])*4;
                }
            }
        }
            if(middle){
                result+=2;
            }
        return result;
    }
}