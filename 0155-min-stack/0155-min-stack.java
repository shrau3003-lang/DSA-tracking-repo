class MinStack {
    Stack<int[]> st;

    public MinStack() {
        st = new Stack<>();
    }

    public void push(int val) {
        int min = val;

        if(!st.isEmpty()) {
            min = Math.min(val, st.peek()[1]);
        }

        st.push(new int[]{val, min});
    }

    public void pop() {
        st.pop();
    }

    public int top() {
        return st.peek()[0];
    }

    public int getMin() {
        return st.peek()[1];
    }
}

/*class MinStack {
  Stack<int[]> st;
  
    public MinStack() {
        st = new Stack<>();
    }
    
    public void push(int value) {

    int min = value;
  if(!st.isEmpty())
    {
    min = Math.min(value, st.peek()[1]);
    }
    st.push(new int[]{value, min});
    }
    
    public void pop() {
        st.pop();
    }
    
    public int top() {
        return st.peek()[0];
    }
    
    public int getMin() {
      return st.peek()[1];
    }
}*/



/*class MinStack {
  Stack<Integer> st;
    public MinStack() {
        st = new Stack<>();
    }
    
    public void push(int value) {
        st.push(value);
    }
    
    public void pop() {
        st.pop();
    }
    
    public int top() {
        return st.peek();
    }
    
    public int getMin() {
        int min = Integer.MAX_VALUE;
        for(int i=0; i<st.size(); i++)
        {
          if(st.get(i)<min)
          {
            min = st.get(i);
          }
        }
        return min;
    }
}*/

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */