class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        List<int[]> result = new ArrayList<>();

        int start = intervals[0][0];
        int end = intervals[0][1];
        int i = 0;
        while (i < intervals.length) {

            if (start <= intervals[i][1] && end >= intervals[i][0]) {

                start = Math.min(start, intervals[i][0]);
                end = Math.max(end, intervals[i][1]);
            } else {
                result.add(new int[] { start, end });
                start = intervals[i][0];
                end = intervals[i][1];
            }
            i++;
        }
        result.add(new int[] { start, end });

        return result.toArray(new int[0][]);
    }
}