class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int haveGas = 0;
        int requiredCost = 0;

        for (int i = 0; i < gas.length; i++) {
            haveGas += gas[i];
            requiredCost += cost[i];
        }

        if (haveGas < requiredCost) {
            return -1;
        }
        int idx = 0;
        int prev = 0;
        for (int i = 0; i < gas.length; i++) {
            prev += gas[i] - cost[i];
            if (prev < 0) {
                prev = 0;
                idx = i + 1;
            }
        }

        return idx;
    }
}