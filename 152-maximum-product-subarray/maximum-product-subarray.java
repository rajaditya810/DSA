class Solution {
    public int maxProduct(int[] arr) {
       int n = arr.length;
        int maxEnding = arr[0];
        int minEnding = arr[0];
        int ans = arr[0];

        for(int i = 1;i<n;i++){
            int v1 = arr[i];
            int v2 = maxEnding * arr[i];
            int v3 = minEnding * arr[i];
            maxEnding = Math.max(v1, Math.max(v2, v3));
            minEnding = Math.min(v1, Math.min(v2, v3));
            ans = Math.max(ans, Math.max(maxEnding, minEnding));
        }
        return ans;
    }
}