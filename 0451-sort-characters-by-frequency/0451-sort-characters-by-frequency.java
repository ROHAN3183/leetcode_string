class Solution {

    class Pair {
        Character key;
        int freq;

        Pair(Character key, int freq) {
            this.key = key;
            this.freq = freq;
        }
    }

    public String frequencySort(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        PriorityQueue<Pair> pq = new PriorityQueue<>((a, b) -> Integer.compare(b.freq, a.freq));
        String ans = "";

        for (int i = 0; i < s.length(); i++) {
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0) + 1);
        }

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            Character key = entry.getKey();
            int value = entry.getValue();

            pq.offer(new Pair(key, value));
        }

        while (!pq.isEmpty()) {

            Pair node = pq.poll();
            Character key = node.key;
            int freq = node.freq;

            for (int i = 0; i < freq; i++) {
                ans += key;
            }

        }

        return ans;
    }
}