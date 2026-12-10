class MedianFinder {

    // Max Heap: Stores the smaller half of numbers.
    PriorityQueue<Integer> left =
        new PriorityQueue<>(Collections.reverseOrder());

    // Min Heap: Stores the larger half of numbers.
    PriorityQueue<Integer> right =
        new PriorityQueue<>();

    public MedianFinder() {
        // Initialize both heaps.
    }

    public void addNum(int num) {

        // If left is empty OR num if smaller than left.peek(),
        // insert into left Max Heap.
        if (left.isEmpty() || num < left.peek()) {
            left.add(num);
        } else {
            // Otherwise, insert into right Min Heap.
            right.add(num);
        }

        // If left has more than one extra element,
        // move its largest element to right.
        if (left.size() - right.size() > 1) {
            right.add(left.poll());
        }

        // If right has more elements,
        // move its smallest element to left.
        else if (left.size() < right.size()) {
            left.add(right.poll());
        }
    }

    public double findMedian() {

        // If both heaps have equal elements,
        // median is the average of both top elements.
        if (left.size() == right.size()) {
            return (double) (left.peek() + right.peek()) / 2;
        }

        // Otherwise, left has one extra element.
        // Its top element is the median.
        return left.peek();
    }
}
/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */