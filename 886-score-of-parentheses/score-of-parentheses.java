class Solution {
    public int scoreOfParentheses(String s) {
        int stack[] = new int[s.length()+1];
        int top = 0;
        for(char ch : s.toCharArray()){
            if(ch=='('){
                stack[++top]=0;
            }
            else{
                int val = stack[top--];
                stack[top]+=Math.max(2*val,1);
            }
        }
        return stack[0];
    }
}