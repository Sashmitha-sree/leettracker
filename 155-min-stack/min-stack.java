class MinStack {
    Stack<Integer> st;
    Stack<Integer> minStack;
    public MinStack() {
        minStack=new Stack<>();
        st=new Stack<>();
    }
    
    public void push(int val) {
        st.push(val);
        if(minStack.isEmpty() || minStack.peek()>=val){
            minStack.push(val);
        }
        
    }

    public void pop() {
        int p=st.pop();
        if(!minStack.isEmpty() && minStack.peek()==p){
            minStack.pop();
        }
    }

    public int top() {
        return st.peek();
    }

    public int getMin() {
        return minStack.peek();
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */