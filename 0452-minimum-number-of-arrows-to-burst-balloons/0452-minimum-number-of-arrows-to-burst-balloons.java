class Solution {
    public int findMinArrowShots(int[][] arr) {
        Arrays.sort(arr, (a, b) -> {
            if (a[0] == b[0]) {
                return Integer.compare(b[1], a[1]);
            }
            return Integer.compare(a[0], b[0]);
        });

        int start = arr[0][0];
        int end = arr[0][1];
        int ans = 1;
        int i = 1;
        while (i < arr.length) {

            if (end >= arr[i][0]) {
                end = Math.min(end, arr[i][1]);

            } else {
                ans++;
                end = arr[i][1];
            }
            i++;
        }
        return ans;
    }
}