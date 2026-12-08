class Solution {
    public int minAddToMakeValid(String s) {
        Stack<Character> stack = new Stack<>();
        return helper(s,stack,0);
    }
    int helper(String s,Stack<Character> stack,int i){
        int count = 0;
        while(i<s.length()){
            if(s.charAt(i) == ')'){
                //check the peek 
                if(!stack.isEmpty() && stack.peek() =='('){
                    stack.pop();
                    i++;
                }else{
                    stack.push(s.charAt(i));
                    i++;
                }
            }else{
                stack.push(s.charAt(i));
                i++;
            }     

        }
        //number of brackets we need to add are the number of characters that are present at the end after traversing the whole string s and poping the matched ones
        if(stack.isEmpty()){
            return count;
        }
        while(!stack.isEmpty()){
            stack.pop();
            count++;
        }
        return count;
    }
}