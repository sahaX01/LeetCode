class StockSpanner {
    Stack<Integer> st = new Stack<>();
    ArrayList<Integer> ll = new ArrayList<>();
    public StockSpanner() {
        
    }
    
    public int next(int price) {
        ll.add(price);
        int i = ll.size() - 1;
        while(!st.isEmpty() && price >= ll.get(st.peek())){
            st.pop();
        }
        int span;
        if(st.isEmpty()){
          span = i + 1;
        }else{
            int prevHigh = st.peek();
            span = i - prevHigh;
        }
        st.push(i);
        return span;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */