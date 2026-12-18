class Pair {
    String s;
    int i;

    Pair(String s, int i) {
        this.s = s;
        this.i = i;
    }
}

class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> set = new HashSet<>();
        for (String s : wordList) {
            set.add(s);
        }

        Queue<Pair> q = new LinkedList<>();

        q.add(new Pair(beginWord, 1));

        while (!q.isEmpty()) {
            Pair p = q.poll();
            String str = p.s;
            int level = p.i;

            StringBuilder sb = new StringBuilder(str);
            for (int i = 0; i < sb.length(); i++) {
                char original = sb.charAt(i);
                for (char ch = 'a'; ch <= 'z'; ch++) {
                    sb.setCharAt(i, ch);
                    if (sb.toString().equals(endWord) && set.contains(sb.toString())) {
                        return level + 1;
                    }
                    if (set.contains(sb.toString())) {
                        q.add(new Pair(sb.toString(), level + 1));
                        set.remove(sb.toString());
                    }
                }
                sb.setCharAt(i, original);
            }
        }

        return 0;
    }
}