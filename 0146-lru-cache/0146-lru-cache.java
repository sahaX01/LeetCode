class LRUCache {

    class Node {
        int key, value;
        Node prev, next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    HashMap<Integer, Node> map; // Stores key -> Node for O(1) access
    Node head, tail;            // Dummy nodes
    int capacity;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        map = new HashMap<>();

        head = new Node(-1, -1);
        tail = new Node(-1, -1);

        head.next = tail; // Initially head connects to tail
        tail.prev = head;
    }

    // Removes a node from the Doubly Linked List
    private void remove(Node node) {
        Node previousNode = node.prev;
        Node afterNode = node.next;

        previousNode.next = afterNode;
        afterNode.prev = previousNode;
    }

    // Inserts a node immediately after head (MRU position)
    private void insert(Node node) {
        Node afterHead = head.next;

        head.next = node;
        node.prev = head;

        node.next = afterHead;
        afterHead.prev = node;
    }

    public int get(int key) {

        // Key doesn't exist
        if (!map.containsKey(key))
            return -1;

        Node node = map.get(key);

        // Accessed node becomes most recently used
        remove(node);
        insert(node);

        return node.value;
    }

    public void put(int key, int value) {

        // Case 1: Key already exists
        if (map.containsKey(key)) {
            Node node = map.get(key);

            node.value = value; // Update value

            remove(node);
            insert(node); // Move to MRU(Most recent used) position 
                          // MRU -> just after head
        } else {

            // Case 2: New key and cache is full
            if (capacity == map.size()) {

                Node lru = tail.prev; // Least recently used node

                remove(lru);          // Remove from DLL
                map.remove(lru.key);  // Remove from HashMap

                Node node = new Node(key, value);
                insert(node); // Move to MRU position
                map.put(key, node);

            } else {

                // Case 3: New key and space is available
                Node node = new Node(key, value);

                map.put(key, node);
                insert(node); // Move to MRU position
            }
        }
    }
}
/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */