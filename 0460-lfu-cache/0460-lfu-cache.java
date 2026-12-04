
class LFUCache {

    class Node {
        int key, value, freq;
        Node prev, next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
            this.freq = 1; // Every new node starts with frequency 1
        }
    }

    class DoublyLinkedList {
        Node head, tail;
        int size;

        DoublyLinkedList() {
            head = new Node(-1, -1);
            tail = new Node(-1, -1);

            head.next = tail;
            tail.prev = head;
            size = 0;
        }

        // Add node at front (Most Recently Used)
        void add(Node node) {
            Node afterHead = head.next;
            head.next = node;
            node.prev = head;
            node.next = afterHead;
            afterHead.prev = node;

            size++;
        }

        // Remove a particular node from DLL
        void remove(Node node) {
            Node previousNode = node.prev;
            Node afterNode = node.next;

            previousNode.next = afterNode;
            afterNode.prev = previousNode;

            size--;
        }

        // Remove LRU node (last node before tail)
        Node removeLRU() {
            if (size == 0) return null;

            Node node = tail.prev;
            remove(node);
            return node;
        }
    }

    // key -> Node
    HashMap<Integer, Node> map;

    // frequency -> Doubly Linked List
    HashMap<Integer, DoublyLinkedList> freqMap;

    int capacity;
    int minFreq; // Tracks minimum frequency in cache

    public LFUCache(int capacity) {
        this.capacity = capacity;
        this.minFreq = 0;

        map = new HashMap<>();
        freqMap = new HashMap<>();
    }

    // Increase frequency of an accessed/updated node
    private void updateFreq(Node node) {

        int oldFreq = node.freq;

        // Remove node from its previous frequency list
        DoublyLinkedList oldList = freqMap.get(oldFreq);
        oldList.remove(node);

        // If minimum frequency list becomes empty, increase minFreq
        if (oldFreq == minFreq && oldList.size == 0) {
            minFreq++;
        }

        // Increase node frequency
        node.freq++;

        // Add node to its new frequency list
        freqMap.putIfAbsent(node.freq, new DoublyLinkedList());
        freqMap.get(node.freq).add(node);
    }

    public int get(int key) {

        // Key doesn't exist
        if (!map.containsKey(key)) return -1;

        Node node = map.get(key);

        // Access increases frequency
        updateFreq(node);

        return node.value;
    }

    public void put(int key, int value) {

        // Edge case: zero capacity
        if (capacity == 0) return;

        // Case 1: Key already exists
        if (map.containsKey(key)) {
            Node node = map.get(key);

            node.value = value;

            // Updating an existing key also increases frequency
            updateFreq(node);
        }

        // Case 2: New key
        if (!map.containsKey(key)) {

            // If cache is full, evict LFU node
            if (map.size() == capacity) {

                // Get list having minimum frequency
                DoublyLinkedList list = freqMap.get(minFreq);

                // Remove LRU node from that frequency list
                Node lfu = list.removeLRU();

                // Remove evicted key from main HashMap
                map.remove(lfu.key);
            }

            // Create new node (frequency = 1)
            Node node = new Node(key, value);

            // Every new node starts at frequency 1
            minFreq = 1;

            freqMap.putIfAbsent(1, new DoublyLinkedList());

            // Insert into frequency 1 list
            freqMap.get(1).add(node);

            // Store key -> Node
            map.put(key, node);
        }
    }
}
/**
 * Your LFUCache object will be instantiated and called as such:
 * LFUCache obj = new LFUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */