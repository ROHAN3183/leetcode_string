class Solution {
    class Pair {
        char ch;
        int freq;

        Pair(char ch, int freq) {
            this.ch = ch;
            this.freq = freq;
        }
    }

    public String reorganizeString(String s) {
        PriorityQueue<Pair> pq = new PriorityQueue<>((a, b) -> Integer.compare(b.freq, a.freq));
        int[] freq = new int[26];
        String ans = "";
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }
        int n = (s.length() + 1) / 2;

        for (int i = 0; i < 26; i++) {
            if (freq[i] > n) {
                return "";
            }
        }

        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                pq.offer(new Pair((char) ('a' + i), freq[i]));
            }
        }

        while (pq.size() >= 2) {

            Pair first = pq.poll();
            Pair second = pq.poll();

            ans += first.ch + "" + second.ch;

            if (first.freq - 1 > 0) {
                pq.offer(new Pair(first.ch, first.freq - 1));
            }
            if (second.freq - 1 > 0) {
                pq.offer(new Pair(second.ch, second.freq - 1));
            }

        }
        if (pq.size() > 0) {
            ans += pq.poll().ch;
        }
        return ans;
    }
}