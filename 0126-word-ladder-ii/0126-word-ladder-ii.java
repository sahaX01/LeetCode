class Solution {

    List<List<String>> ans = new ArrayList<>();
    Map<String, List<String>> map = new HashMap<>();

    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {

        Set<String> set = new HashSet<>(wordList);

        if (!set.contains(endWord)) return ans;

        Queue<String> q = new LinkedList<>();

        q.add(beginWord);
        set.remove(beginWord);

        boolean found = false;

        while (!q.isEmpty() && !found) {

            int size = q.size();

            Set<String> visited = new HashSet<>();

            for (int k = 0; k < size; k++) {

                String word = q.poll();

                StringBuilder sb = new StringBuilder(word);

                for (int i = 0; i < word.length(); i++) {

                    char original = sb.charAt(i);

                    for (char ch = 'a'; ch <= 'z'; ch++) {

                        if (ch == original) continue;

                        sb.setCharAt(i, ch);

                        String temp = sb.toString();

                        if (set.contains(temp)) {

                            map.putIfAbsent(temp, new ArrayList<>());
                            map.get(temp).add(word);

                            if (temp.equals(endWord)) {
                                found = true;
                            }

                            if (visited.add(temp)) {
                                q.add(temp);
                            }
                        }
                    }

                    sb.setCharAt(i, original);
                }
            }

            set.removeAll(visited);
        }

        if (found) {
            List<String> path = new ArrayList<>();
            path.add(endWord);

            dfs(endWord, beginWord, path);
        }

        return ans;
    }

    void dfs(String word, String beginWord, List<String> path) {

        if (word.equals(beginWord)) {

            List<String> temp = new ArrayList<>(path);
            Collections.reverse(temp);

            ans.add(temp);
            return;
        }

        if (!map.containsKey(word)) return;

        for (String parent : map.get(word)) {

            path.add(parent);

            dfs(parent, beginWord, path);

            path.remove(path.size() - 1);
        }
    }
}