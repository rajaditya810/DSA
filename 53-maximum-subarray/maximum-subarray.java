class Solution {
    public int maxSubArray(int[] arr) {
    int n = arr.length;
        int ans = arr[0];
        int bestEnding = arr[0];

        for (int i = 1; i < n; i++) {
            int v1 = bestEnding + arr[i];
            int v2 = arr[i];
            bestEnding = Math.max(v1, v2);
            ans = Math.max(ans, bestEnding);
        }
        return ans;
}
}