class Solution {

    class Pair {
        String start;
        int step;

        Pair(String start, int step) {
            this.start = start;
            this.step = step;
        }
    }

    public int ladderLength(String beginWord, String endWord, List<String> wordList) {

        Queue<Pair> queue = new LinkedList<>();
        HashSet<String> set = new HashSet<>();
        queue.add(new Pair(beginWord, 0));

        for (int i = 0; i < wordList.size(); i++) {
            set.add(wordList.get(i));
        }

        while (!queue.isEmpty()) {

            Pair pair = queue.poll();
            String start = pair.start;
            int step = pair.step;

            if (start.equals(endWord)) {
                return step + 1;
            }

            for (int i = 0; i < start.length(); i++) {
                StringBuilder str = new StringBuilder(start);
                for (int j = 0; j < 26; j++) {
                    str.setCharAt(i, (char) ('a' + j));
                    String s = str.toString();

                    if (set.contains(s)) {
                        queue.add(new Pair(s, step + 1));
                        set.remove(s);
                    }
                }

            }

        }
        return 0;
    }
}