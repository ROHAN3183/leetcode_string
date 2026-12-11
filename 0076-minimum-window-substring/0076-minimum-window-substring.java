
class Solution {
    public String minWindow(String s, String t) {

        HashMap<Character, Integer> map = new HashMap<>();

        for (int x = 0; x < t.length(); x++) {
            char ch = t.charAt(x);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        int i = 0;
        int j = 0;
        int count = t.length();

        int min = Integer.MAX_VALUE;
        int start = 0;

        while (j < s.length()) {

            char ch = s.charAt(j);

            if (map.containsKey(ch)) {
                if (map.get(ch) > 0) {
                    count--;
                }

                map.put(ch, map.get(ch) - 1);
            }

            while (count == 0) {

                if (j - i + 1 < min) {
                    min = j - i + 1;
                    start = i;
                }

                char left = s.charAt(i);

                if (map.containsKey(left)) {
                    map.put(left, map.get(left) + 1);

                    if (map.get(left) > 0) {
                        count++;
                    }
                }

                i++;
            }

            j++;
        }

        return min == Integer.MAX_VALUE ? "" : s.substring(start, start + min);
    }
}
