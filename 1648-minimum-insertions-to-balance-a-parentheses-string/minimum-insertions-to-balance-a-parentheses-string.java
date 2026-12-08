class Solution {
    public int minInsertions(String s) {
        Stack<Character> stack = new Stack<>();
        return helper(s,stack,0);
    }
    int helper(String s,Stack<Character> stack,int i){
        int count = 0;
        while(i<s.length()){
            if(s.charAt(i) == '('){
                stack.push('(');
                i++;
            }else if(s.charAt(i) ==')' && i<s.length()-1 && s.charAt(i+1) == ')'){
                if(!stack.isEmpty() && stack.peek() == '('){
                    stack.pop();
                    i = i+2;
                }else{
                    //we need to push both )
                    count++;
                    i=i+2;
                }
            }else{
                //means we have only one )
                if(!stack.isEmpty() && stack.peek()=='('){
                    stack.pop();
                    count++;
                }else{
                    count = count+2;
                }
                i++;
            }
        }
        while(!stack.isEmpty()){
            if(stack.peek() =='('){
                //means we need two ) 
                stack.pop();
                count = count+2;
            }else{
                //now check is there another
                stack.pop();
                count = count+2;
            }
        }
        return count;
    }
}