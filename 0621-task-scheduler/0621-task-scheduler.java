class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] freq = new int[26];
        for (char ch : tasks) {
            freq[ch - 'A']++;
        }
        Arrays.sort(freq);

        int chunk = freq[25] - 1;
        int idalSpot = chunk * n;

        for (int i = 24; i >= 0; i--) {
            idalSpot -= Math.min(freq[i], chunk);

        }

        if (idalSpot > 0) {
            return tasks.length + idalSpot;
        }
        return tasks.length;
    }
}