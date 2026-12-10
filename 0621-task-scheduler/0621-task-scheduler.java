class Solution {
    public int leastInterval(char[] tasks, int n) {
        int map[] = new int[26];

        for (char ch : tasks) {
            map[ch - 'A']++;
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        for (int x : map) {
            if (x != 0) {
                pq.add(x);
            }
        }

        int time = 0;
        while (!pq.isEmpty()) {
            ArrayList<Integer> temp = new ArrayList<>();

            for (int i = 1; i <= n + 1; i++) {
                if (!pq.isEmpty()) {
                    int freq = pq.poll();
                    freq--;
                    temp.add(freq);
                }

            }

            for (int num : temp) {
                if (num != 0) {
                    pq.add(num);
                }
            }

            if (pq.isEmpty()) {
                time += temp.size();
            } else {
                time += n + 1;
            }
        }

        return time;
    }
}

// Core Intuition – Revision
// 1. Count frequency of each task using an array.
// 2. Use Max Heap to execute the most frequent task first.
// 3. Execute at most n + 1 tasks in one cycle.
// 4. Decrease frequencies and store them in temp to avoid repeating tasks in the same cycle.
// 5. Reinsert non-zero frequencies into the heap.
// 6. If heap is empty, add temp.size(); otherwise add n + 1 (including idle time).