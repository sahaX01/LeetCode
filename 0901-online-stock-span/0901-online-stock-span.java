class StockSpanner {

    // 1. Stack stores indices of previous greater prices.
    Stack<Integer> st = new Stack<>();

    // 2. Store all stock prices to access previous prices.
    ArrayList<Integer> ll = new ArrayList<>();

    public StockSpanner() {

    }

    public int next(int price) {

        // 3. Add current price to the list.
        ll.add(price);

        // 4. Get current day's index.
        int i = ll.size() - 1;

        // 5. Pop all previous prices smaller than or equal
        //    to the current price (monotonic decreasing stack).
        while(!st.isEmpty() && price >= ll.get(st.peek())){
            st.pop();
        }

        int span;

        // 6. If stack is empty, all previous prices are
        //    smaller than or equal to current price.
        if(st.isEmpty()){
            span = i + 1;
        }else{

            // 7. Find previous greater price's index.
            int prevHigh = st.peek();

            // 8. Calculate span using index difference.
            span = i - prevHigh;
        }

        // 9. Push current index into stack.
        st.push(i);

        // 10. Return current stock span.
        return span;
    }
}

// Time Complexity: O(1) amortized per next() call.
// Space Complexity: O(N) for Stack and ArrayList.

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */