class MinStack {
    ArrayList<Integer> ll;
    int min = Integer.MAX_VALUE;
    public MinStack() {
        ll = new ArrayList<>();
    }
    
    public void push(int value) {
        min = Math.min(min, value);
        ll.add(value);
    }
    
    public void pop() {
        ll.remove(ll.size()-1);
        min = Integer.MAX_VALUE;

        for(int x : ll){
            min = Math.min(min, x);
        }
    }
    
    public int top() {
        return ll.get(ll.size()-1);
    }
    
    public int getMin() {
        return min;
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