class Solution {
    public int longestValidParentheses(String s) {
        //substring means,we need to have continus valid only 
        Stack<Integer> stack = new Stack<>();
        return check(s,stack);
    }
    int check(String s,Stack<Integer> stack){
        //we push when we found ( and check to pop or not if we have )
        int lastInvalid = -1;
        int maxLength = 0;
        for(int i = 0;i<s.length();i++){
            if(s.charAt(i) == '('){
                //open parantheses so push
                stack.push(i);
                 //keep track of last item of invalid paranthases
            }else{
                //means we are at )
                //check if ( is present or not also need to check if it is continus or not
                if(!stack.isEmpty()){
                    stack.pop();
                }else{
                    lastInvalid = i;
                }
                int currentLength = 0;
                if(stack.isEmpty()){
                    currentLength = i - lastInvalid;
                }else{
                    currentLength = i-stack.peek();
                }
                maxLength = Math.max(currentLength,maxLength);
            }
        }
        return maxLength;
    }
}