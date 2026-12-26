class Solution {
    public int eraseOverlapIntervals(int[][] arr) {
        Arrays.sort(arr, (a, b) -> Integer.compare(a[0], b[0]));

        int start = arr[0][0];
        int end = arr[0][1];
        int count = 0;

        for (int i = 1; i < arr.length; i++) {

            if (start < arr[i][1] && arr[i][0] < end) {
                count++;
            } else {
                start = Math.min(start, arr[i][0]);
                end = Math.max(end, arr[i][1]);
            }

        }
        return count;
    }
}