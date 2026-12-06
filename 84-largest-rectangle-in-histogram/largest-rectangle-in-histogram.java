class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack<Integer> stack = new Stack<>();
        return area(heights,stack);
    }
    //we use stack for optimal approach,take a stack push the height, and if next height is smaller thank the present height we pop till we get the element that is smaller than the element that need to be pushed,and take all elemnts that we poped to push one single element ,find minof its height and find width and multiply it
    int area(int[] heights,Stack<Integer> stack){
        int maxArea = 0;
        for(int i = 0;i<heights.length;i++){
            
            while(!stack.isEmpty() && heights[i]<heights[stack.peek()]){
               int popIndex =  stack.pop();
               int height = heights[popIndex];
               int width;
               if(stack.isEmpty()){
                width =i;
               }else{
                width = i - stack.peek() - 1;
               }
               int area = height*width;
               maxArea = Math.max(area,maxArea);
            }
            stack.push(i);
        }
        //if all elements are in increasing order mean above case never voilates and it wont calculate the area so to overcome it we do
        while(!stack.isEmpty()){
           int popIndex =  stack.pop();
           int height = heights[popIndex];
           int width;
           if(stack.isEmpty()){
               width =heights.length;
           }else{
               width = heights.length - stack.peek() - 1;
            }
            int area = height*width;
             maxArea = Math.max(area,maxArea);
        }
        return maxArea;
    }

}