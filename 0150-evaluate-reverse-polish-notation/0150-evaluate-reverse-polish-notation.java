class Solution {
    public int evalRPN(String[] tokens) {
        

        Stack<Integer> stack = new Stack<>();
        for(String str : tokens)
        {
            if(str.equals("+") || str.equals("-") || str.equals("*") || str.equals("/"))
            {
                // in this case we are going to pop top two elements then cal, then push
                int second = stack.pop();
                int first = stack.pop();
                if(str.equals("+")) stack.push(first+second);
                else if(str.equals("-")) stack.push(first - second);
                else if(str.equals("*")) stack.push(first*second);
                else stack.push(first/second);
            }
            else
            {
                // in this case we are going to push into stack
                // input is String type we need Integer so Integer.parseInt()
                stack.push(Integer.parseInt(str));
            }
        }
        return stack.pop(); // last element in the stack contains the overal result
    }
}