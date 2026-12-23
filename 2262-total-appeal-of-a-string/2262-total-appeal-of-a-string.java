class Solution {
    public long appealSum(String s) {
        int  ans[] = new int[26];
        int n = s.length();
        Arrays.fill(ans,-1);
        long a = 0;
        for(int i=0;i<s.length();i++){
            int ch = s.charAt(i)-'a';
            a+=(long)(i-ans[ch])*(n-i);
            ans[ch]=i;
        }
        return a;
    }
}